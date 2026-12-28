"""Generate analysis graphs for Tahap 6 (Sorting & Searching experiments).

Reads:
    - results/sorting_results.csv
    - results/searching_results.csv

Outputs:
    - graphs/sorting_comparison.png
    - graphs/sorting_bigo_validation.png
    - graphs/searching_comparison.png
    - graphs/searching_detail_fast.png
"""

from pathlib import Path
import csv
import numpy as np
import matplotlib.pyplot as plt
import matplotlib.ticker as mticker


ROOT_DIR = Path(__file__).resolve().parent.parent
RESULTS_DIR = ROOT_DIR / "results"
GRAPHS_DIR = ROOT_DIR / "graphs"

SIZES = [100, 1000, 5000, 10000]
SORT_CONDITIONS = ["Random", "Ascending", "Descending"]
SEARCH_POSITIONS = ["Awal", "Tengah", "Akhir", "Tidak ditemukan"]

SORT_COLORS = {
    "Insertion": "#D95F02",
    "MergeSort": "#1B9E77",
}
SORT_LABELS = {
    "Insertion": "Insertion Sort",
    "MergeSort": "Merge Sort",
}
SORT_MARKERS = {
    "Insertion": "o",
    "MergeSort": "s",
}

SEARCH_COLORS = {
    "LinearSearch": "#E41A1C",
    "BinarySearch": "#377EB8",
    "InterpolationSearch": "#4DAF4A",
    "FibonacciSearch": "#984EA3",
}
SEARCH_LABELS = {
    "LinearSearch": "Linear Search",
    "BinarySearch": "Binary Search",
    "InterpolationSearch": "Interpolation Search",
    "FibonacciSearch": "Fibonacci Search",
}
SEARCH_MARKERS = {
    "LinearSearch": "o",
    "BinarySearch": "s",
    "InterpolationSearch": "^",
    "FibonacciSearch": "D",
}


def setup_style() -> None:
    plt.rcParams.update({
        "figure.facecolor": "white",
        "axes.facecolor": "#FAFAFA",
        "axes.edgecolor": "#CCCCCC",
        "axes.linewidth": 0.9,
        "axes.grid": True,
        "grid.color": "#E0E0E0",
        "grid.linestyle": "--",
        "grid.linewidth": 0.7,
        "font.family": "DejaVu Sans",
        "font.size": 9.5,
        "axes.titlesize": 11,
        "axes.titleweight": "bold",
        "axes.labelsize": 9.5,
        "legend.frameon": True,
        "legend.facecolor": "white",
        "legend.edgecolor": "#DDDDDD",
        "savefig.dpi": 200,
    })


def fmt_int_id(val: float) -> str:
    return f"{int(round(val)):,}".replace(",", ".")


def fmt_compact(val: float) -> str:
    if val >= 1_000_000:
        return f"{val / 1_000_000:.2f} jt".replace(".", ",")
    if val >= 1_000:
        return f"{val / 1_000:.1f} rb".replace(".", ",")
    if val == int(val):
        return f"{int(val)}"
    return f"{val:.1f}".replace(".", ",")


def load_sorting_data() -> dict:
    data = {}
    with open(RESULTS_DIR / "sorting_results.csv", mode="r", encoding="utf-8") as f:
        reader = csv.DictReader(f)
        for row in reader:
            alg = row["Algoritma"].strip()
            size = int(row["Ukuran"].strip())
            cond = row["Kondisi"].strip()
            time_ns = float(row["Rata-rata Waktu (ns)"].strip())
            comps = float(row["Rata-rata Perbandingan"].strip())
            data[(alg, cond, size)] = (time_ns, comps)
    return data


def load_searching_data() -> dict:
    data = {}
    with open(RESULTS_DIR / "searching_results.csv", mode="r", encoding="utf-8") as f:
        reader = csv.DictReader(f)
        for row in reader:
            alg = row["Algoritma"].strip()
            size = int(row["Ukuran"].strip())
            pos = row["Posisi Target"].strip()
            target = int(row["Target"].strip())
            idx = int(row["Indeks"].strip())
            time_ns = float(row["Rata-rata Waktu (ns)"].strip())
            comps = float(row["Rata-rata Pemeriksaan"].strip())
            data[(alg, pos, size)] = (time_ns, comps, target, idx)
    return data


def plot_sorting_comparison(sort_data: dict) -> None:
    fig, axes = plt.subplots(2, 3, figsize=(16, 9.2), sharex=True)
    fig.suptitle(
        "Perbandingan Kinerja Algoritma Sorting: Insertion Sort vs Merge Sort\n"
        "(Dataset Reservasi Hotel, Rata-rata 5 Pengulangan, Urutan Ascending)",
        fontsize=14,
        fontweight="bold",
        y=0.98,
    )

    x_idx = np.arange(len(SIZES))
    x_labels = [fmt_int_id(s) for s in SIZES]

    for col, cond in enumerate(SORT_CONDITIONS):
        ax_time = axes[0, col]
        ax_comp = axes[1, col]

        for alg in ["Insertion", "MergeSort"]:
            times_ms = [sort_data[(alg, cond, s)][0] / 1_000_000.0 for s in SIZES]
            comps = [sort_data[(alg, cond, s)][1] for s in SIZES]

            line_t = ax_time.plot(
                x_idx,
                times_ms,
                marker=SORT_MARKERS[alg],
                linewidth=2.3,
                markersize=7,
                color=SORT_COLORS[alg],
                label=SORT_LABELS[alg],
            )
            ax_comp.plot(
                x_idx,
                comps,
                marker=SORT_MARKERS[alg],
                linewidth=2.3,
                markersize=7,
                color=SORT_COLORS[alg],
                label=SORT_LABELS[alg],
            )

            # Value labels on top & bottom panels
            for i, (t, c) in enumerate(zip(times_ms, comps)):
                offset_t = 7 if (alg == "Insertion" and cond != "Ascending") or (alg == "MergeSort" and cond == "Ascending") else -13
                if cond == "Random" and i <= 1:
                    offset_t = 7 if alg == "Insertion" else -13
                t_label = f"{t:.3f} ms" if t < 1 else f"{t:.2f} ms"
                t_label = t_label.replace(".", ",")
                ax_time.annotate(
                    t_label,
                    (x_idx[i], t),
                    textcoords="offset points",
                    xytext=(0, offset_t),
                    ha="center",
                    fontsize=7.6,
                    color=SORT_COLORS[alg],
                    fontweight="bold",
                )

                offset_c = 7 if (alg == "Insertion" and cond != "Ascending") or (alg == "MergeSort" and cond == "Ascending") else -13
                ax_comp.annotate(
                    fmt_compact(c),
                    (x_idx[i], c),
                    textcoords="offset points",
                    xytext=(0, offset_c),
                    ha="center",
                    fontsize=7.6,
                    color=SORT_COLORS[alg],
                    fontweight="bold",
                )

        ax_time.set_title(f"Kondisi: {cond}")
        ax_comp.set_xlabel("Ukuran Data (n)")
        ax_comp.set_xticks(x_idx)
        ax_comp.set_xticklabels(x_labels)

        # Give y-axis breathing room for annotations (top and bottom near 0)
        y_min_t, y_max_t = ax_time.get_ylim()
        ax_time.set_ylim(-0.14 * y_max_t, y_max_t * 1.18)
        y_min_c, y_max_c = ax_comp.get_ylim()
        ax_comp.set_ylim(-0.15 * y_max_c, y_max_c * 1.18)

        ax_comp.yaxis.set_major_formatter(mticker.FuncFormatter(lambda v, _: fmt_compact(v)))

        if col == 0:
            ax_time.set_ylabel("Rata-rata Waktu Eksekusi (ms)")
            ax_comp.set_ylabel("Rata-rata Jumlah Perbandingan")

    handles, labels = axes[0, 0].get_legend_handles_labels()
    fig.legend(handles, labels, loc="upper center", bbox_to_anchor=(0.5, 0.905), ncol=2, fontsize=10.5)
    fig.text(
        0.5,
        0.012,
        "Catatan: Pada kondisi Ascending ukuran n=5.000 & n=10.000, Insertion Sort jauh lebih cepat karena O(n) (hanya n-1 perbandingan). "
        "Fluktuasi kecil waktu pada n=1.000 dipengaruhi JIT/penjadwalan JVM.",
        ha="center",
        fontsize=8.5,
        color="#555555",
        style="italic",
    )
    plt.tight_layout(rect=[0, 0.035, 1, 0.885])
    fig.savefig(GRAPHS_DIR / "sorting_comparison.png")
    plt.close(fig)


def plot_sorting_bigo_validation(sort_data: dict) -> None:
    fig, axes = plt.subplots(1, 2, figsize=(15, 6.2))
    fig.suptitle(
        "Validasi Kompleksitas Big-O & Rasio Performa Algoritma Sorting\n"
        "(Skala Log-Log Jumlah Perbandingan Aktual vs Kurva Teoretis)",
        fontsize=13.5,
        fontweight="bold",
        y=0.98,
    )

    n_arr = np.array(SIZES, dtype=float)
    n_dense = np.logspace(np.log10(100), np.log10(10000), 200)

    ax1 = axes[0]
    # Observed curves
    ins_rand = [sort_data[("Insertion", "Random", s)][1] for s in SIZES]
    ins_asc = [sort_data[("Insertion", "Ascending", s)][1] for s in SIZES]
    ins_desc = [sort_data[("Insertion", "Descending", s)][1] for s in SIZES]
    mrg_rand = [sort_data[("MergeSort", "Random", s)][1] for s in SIZES]
    mrg_asc = [sort_data[("MergeSort", "Ascending", s)][1] for s in SIZES]
    mrg_desc = [sort_data[("MergeSort", "Descending", s)][1] for s in SIZES]

    ax1.loglog(n_arr, ins_desc, "o-", color="#B2182B", linewidth=2.2, markersize=7, label="Insertion Sort (Descending — Worst)")
    ax1.loglog(n_arr, ins_rand, "o--", color="#D95F02", linewidth=2.0, markersize=6, label="Insertion Sort (Random — Average)")
    ax1.loglog(n_arr, ins_asc, "o:", color="#FDAE61", linewidth=2.2, markersize=6, label="Insertion Sort (Ascending — Best)")

    ax1.loglog(n_arr, mrg_rand, "s-", color="#1B9E77", linewidth=2.2, markersize=6.5, label="Merge Sort (Random)")
    ax1.loglog(n_arr, mrg_asc, "s--", color="#66C2A5", linewidth=1.8, markersize=5.5, label="Merge Sort (Ascending)")
    ax1.loglog(n_arr, mrg_desc, "s:", color="#238B45", linewidth=1.8, markersize=5.5, label="Merge Sort (Descending)")

    # Theoretical reference curves
    ax1.loglog(n_dense, n_dense * (n_dense - 1) / 2, color="#B2182B", alpha=0.28, linewidth=5, label=r"Teoretis $n(n-1)/2 \in O(n^2)$")
    ax1.loglog(n_dense, n_dense * np.log2(n_dense), color="#1B9E77", alpha=0.28, linewidth=5, label=r"Teoretis $n \log_2 n \in O(n \log n)$")
    ax1.loglog(n_dense, n_dense - 1, color="#F4A582", alpha=0.35, linewidth=5, label=r"Teoretis $n - 1 \in O(n)$")

    ax1.set_title("Perbandingan Aktual vs Kurva Big-O (Log-Log)")
    ax1.set_xlabel("Ukuran Data (n)")
    ax1.set_ylabel("Jumlah Perbandingan Elemen")
    ax1.set_xticks(SIZES)
    ax1.get_xaxis().set_major_formatter(mticker.FuncFormatter(lambda v, _: fmt_int_id(v)))
    ax1.legend(fontsize=7.9, loc="upper left", ncol=1)

    # Panel 2: Speedup factor (Insertion Time / MergeSort Time) & Comparison Ratio
    ax2 = axes[1]
    x = np.arange(len(SIZES))
    width = 0.26

    for i, cond in enumerate(SORT_CONDITIONS):
        ratios = [
            sort_data[("Insertion", cond, s)][0] / sort_data[("MergeSort", cond, s)][0]
            for s in SIZES
        ]
        color_map = {"Random": "#2B8CBE", "Ascending": "#74C476", "Descending": "#D94801"}
        bars = ax2.bar(x + (i - 1) * width, ratios, width=width, color=color_map[cond], label=f"Kondisi {cond}")
        for bar, r in zip(bars, ratios):
            label_r = f"{r:.2f}x" if r < 0.1 else f"{r:.1f}x"
            ax2.annotate(
                label_r.replace(".", ","),
                (bar.get_x() + bar.get_width() / 2, bar.get_height()),
                textcoords="offset points",
                xytext=(0, 3),
                ha="center",
                fontsize=7.6,
                fontweight="bold",
                color="#333333",
            )

    ax2.axhline(1.0, color="#333333", linestyle="--", linewidth=1.2, label="Impas (1,0x)")
    ax2.set_title("Rasio Waktu: Insertion Sort ÷ Merge Sort\n(> 1x berarti Merge Sort lebih cepat)")
    ax2.set_xlabel("Ukuran Data (n)")
    ax2.set_ylabel("Faktor Speedup Merge Sort (×)")
    ax2.set_xticks(x)
    ax2.set_xticklabels([fmt_int_id(s) for s in SIZES])
    ax2.set_yscale("log")
    ax2.yaxis.set_major_formatter(mticker.FuncFormatter(lambda v, _: f"{v:g}x".replace(".", ",")))
    ax2.set_ylim(0.02, 260)
    ax2.legend(fontsize=8.3, loc="upper center", ncol=2)

    plt.tight_layout(rect=[0, 0, 1, 0.90])
    fig.savefig(GRAPHS_DIR / "sorting_bigo_validation.png")
    plt.close(fig)


def plot_searching_comparison(search_data: dict) -> None:
    fig, axes = plt.subplots(2, 4, figsize=(17.5, 9.0), sharex=True)
    fig.suptitle(
        "Perbandingan Kinerja Algoritma Searching: Linear, Binary, Interpolation, & Fibonacci Search\n"
        "(Data Terurut Ascending, Rata-rata 5 Pengulangan — Skala Log / SymLog)",
        fontsize=14,
        fontweight="bold",
        y=0.98,
    )

    x_idx = np.arange(len(SIZES))
    x_labels = [fmt_int_id(s) for s in SIZES]

    for col, pos in enumerate(SEARCH_POSITIONS):
        ax_time = axes[0, col]
        ax_comp = axes[1, col]

        for alg in ["LinearSearch", "BinarySearch", "InterpolationSearch", "FibonacciSearch"]:
            times_ns = [search_data[(alg, pos, s)][0] for s in SIZES]
            comps = [search_data[(alg, pos, s)][1] for s in SIZES]

            ax_time.plot(
                x_idx,
                times_ns,
                marker=SEARCH_MARKERS[alg],
                linewidth=2.1,
                markersize=6.2,
                color=SEARCH_COLORS[alg],
                label=SEARCH_LABELS[alg],
            )
            ax_comp.plot(
                x_idx,
                comps,
                marker=SEARCH_MARKERS[alg],
                linewidth=2.1,
                markersize=6.2,
                color=SEARCH_COLORS[alg],
                label=SEARCH_LABELS[alg],
            )

        ax_time.set_title(f"Target: {pos}")
        ax_time.set_yscale("log")
        ax_time.set_ylim(60, 260_000)
        ax_time.yaxis.set_major_formatter(mticker.FuncFormatter(lambda v, _: fmt_int_id(v)))

        ax_comp.set_yscale("symlog", linthresh=1.0)
        ax_comp.set_ylim(-0.3, 18_000)
        ax_comp.set_yticks([0, 1, 10, 100, 1000, 10000])
        ax_comp.yaxis.set_major_formatter(mticker.FuncFormatter(lambda v, _: fmt_int_id(v)))
        ax_comp.set_xlabel("Ukuran Data (n)")
        ax_comp.set_xticks(x_idx)
        ax_comp.set_xticklabels(x_labels)

        if pos == "Tidak ditemukan":
            ax_comp.annotate(
                "0 pemeriksaan\n(di luar rentang\nmin–max)",
                xy=(2, 0.05),
                xytext=(1.55, 1.55),
                fontsize=7.1,
                color=SEARCH_COLORS["InterpolationSearch"],
                fontweight="bold",
                ha="center",
                bbox=dict(boxstyle="round,pad=0.22", fc="white", ec=SEARCH_COLORS["InterpolationSearch"], alpha=0.92, lw=0.7),
                arrowprops=dict(arrowstyle="->", color=SEARCH_COLORS["InterpolationSearch"], lw=1.0),
            )

        if col == 0:
            ax_time.set_ylabel("Rata-rata Waktu Eksekusi (ns)\n[Skala Log]")
            ax_comp.set_ylabel("Rata-rata Jumlah Pemeriksaan\n[Skala SymLog]")

    handles, labels = axes[0, 0].get_legend_handles_labels()
    fig.legend(handles, labels, loc="upper center", bbox_to_anchor=(0.5, 0.90), ncol=4, fontsize=10)
    fig.text(
        0.5,
        0.012,
        "Catatan: Interpolation Search menghasilkan 0 pemeriksaan pada target 'Tidak ditemukan' (9.999.999) karena kondisi guard loop "
        "langsung menolak nilai di luar rentang [min, max].",
        ha="center",
        fontsize=8.5,
        color="#555555",
        style="italic",
    )
    plt.tight_layout(rect=[0, 0.035, 1, 0.875])
    fig.savefig(GRAPHS_DIR / "searching_comparison.png")
    plt.close(fig)


def plot_searching_detail_fast(search_data: dict) -> None:
    fig, axes = plt.subplots(2, 4, figsize=(17.5, 8.8), sharex=True)
    fig.suptitle(
        "Detail Perbandingan Searching Cepat: Binary vs Interpolation vs Fibonacci Search\n"
        "(Tanpa Linear Search agar Perbedaan Terlihat Jelas — Skala Linear)",
        fontsize=13.5,
        fontweight="bold",
        y=0.98,
    )

    x_idx = np.arange(len(SIZES))
    x_labels = [fmt_int_id(s) for s in SIZES]
    fast_algs = ["BinarySearch", "InterpolationSearch", "FibonacciSearch"]

    for col, pos in enumerate(SEARCH_POSITIONS):
        ax_time = axes[0, col]
        ax_comp = axes[1, col]

        for alg in fast_algs:
            times_ns = [search_data[(alg, pos, s)][0] for s in SIZES]
            comps = [search_data[(alg, pos, s)][1] for s in SIZES]

            ax_time.plot(
                x_idx,
                times_ns,
                marker=SEARCH_MARKERS[alg],
                linewidth=2.2,
                markersize=6.8,
                color=SEARCH_COLORS[alg],
                label=SEARCH_LABELS[alg],
            )
            ax_comp.plot(
                x_idx,
                comps,
                marker=SEARCH_MARKERS[alg],
                linewidth=2.2,
                markersize=6.8,
                color=SEARCH_COLORS[alg],
                label=SEARCH_LABELS[alg],
            )

            for i, c in enumerate(comps):
                offset_y = 6
                if alg == "InterpolationSearch":
                    offset_y = -11 if pos != "Tidak ditemukan" else 6
                elif alg == "BinarySearch" and pos == "Akhir":
                    offset_y = 6
                ax_comp.annotate(
                    f"{int(round(c))}",
                    (x_idx[i], c),
                    textcoords="offset points",
                    xytext=(0, offset_y),
                    ha="center",
                    fontsize=7.6,
                    color=SEARCH_COLORS[alg],
                    fontweight="bold",
                )

        ax_time.set_title(f"Target: {pos}")
        y_min_t, y_max_t = ax_time.get_ylim()
        ax_time.set_ylim(0, max(y_max_t * 1.15, 1800))
        ax_time.yaxis.set_major_formatter(mticker.FuncFormatter(lambda v, _: fmt_int_id(v)))

        ax_comp.set_ylim(-2.2, 22.5)
        ax_comp.set_xlabel("Ukuran Data (n)")
        ax_comp.set_xticks(x_idx)
        ax_comp.set_xticklabels(x_labels)

        if pos == "Tengah":
            ax_time.annotate(
                "Lonjakan sesaat\n(3.780 ns, efek JVM)",
                xy=(2, search_data[("InterpolationSearch", "Tengah", 5000)][0]),
                xytext=(0.82, 3400),
                fontsize=7.2,
                color=SEARCH_COLORS["InterpolationSearch"],
                fontweight="bold",
                ha="center",
                bbox=dict(boxstyle="round,pad=0.22", fc="white", ec=SEARCH_COLORS["InterpolationSearch"], alpha=0.92, lw=0.7),
                arrowprops=dict(arrowstyle="->", color=SEARCH_COLORS["InterpolationSearch"], lw=1.0),
            )

        if col == 0:
            ax_time.set_ylabel("Rata-rata Waktu Eksekusi (ns)")
            ax_comp.set_ylabel("Rata-rata Jumlah Pemeriksaan")

    handles, labels = axes[0, 0].get_legend_handles_labels()
    fig.legend(handles, labels, loc="upper center", bbox_to_anchor=(0.5, 0.90), ncol=3, fontsize=10.5)
    fig.text(
        0.5,
        0.012,
        "Catatan: Jumlah pemeriksaan bersifat deterministik dan konsisten dengan teori. Interpolation Search sangat unggul "
        "(1–4 pemeriksaan) karena distribusi harga reservasi hotel relatif seragam (Rp200.000–Rp5.000.000).",
        ha="center",
        fontsize=8.5,
        color="#555555",
        style="italic",
    )
    plt.tight_layout(rect=[0, 0.035, 1, 0.875])
    fig.savefig(GRAPHS_DIR / "searching_detail_fast.png")
    plt.close(fig)


def print_summary(sort_data: dict, search_data: dict) -> None:
    print("=== RINGKASAN SORTING (n=10.000) ===")
    for cond in SORT_CONDITIONS:
        it, ic = sort_data[("Insertion", cond, 10000)]
        mt, mc = sort_data[("MergeSort", cond, 10000)]
        print(f"  {cond:10s} | Insertion: {it:11.0f} ns ({ic:10.0f} cmp) | MergeSort: {mt:9.0f} ns ({mc:7.0f} cmp) | Speedup t: {it/mt:.2f}x | Rasio cmp: {ic/mc:.2f}x")

    print("\n=== RINGKASAN SEARCHING (n=10.000) ===")
    for pos in SEARCH_POSITIONS:
        print(f"  Target: {pos}")
        for alg in ["LinearSearch", "BinarySearch", "InterpolationSearch", "FibonacciSearch"]:
            t, c, target, idx = search_data[(alg, pos, 10000)]
            print(f"    {alg:20s} | {t:8.0f} ns | {c:6.1f} pemeriksaan | target={target} | idx={idx}")


def main() -> None:
    GRAPHS_DIR.mkdir(parents=True, exist_ok=True)
    setup_style()

    sort_data = load_sorting_data()
    search_data = load_searching_data()

    plot_sorting_comparison(sort_data)
    plot_sorting_bigo_validation(sort_data)
    plot_searching_comparison(search_data)
    plot_searching_detail_fast(search_data)

    print("Grafik berhasil dibuat di:", GRAPHS_DIR)
    for name in [
        "sorting_comparison.png",
        "sorting_bigo_validation.png",
        "searching_comparison.png",
        "searching_detail_fast.png",
    ]:
        path = GRAPHS_DIR / name
        print(f"  - {name} ({path.stat().st_size:,} bytes)")
    print()
    print_summary(sort_data, search_data)


if __name__ == "__main__":
    main()
