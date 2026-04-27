import java.util.Arrays;

public class Experiment {

    private final Sorter sorter = new Sorter();
    private final Searcher searcher = new Searcher();

    public long measureSortTime(int[] arr, String type) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        long start = System.nanoTime();
        if (type.equals("basic")) sorter.basicSort(copy);
        else sorter.advancedSort(copy);
        return System.nanoTime() - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();
        searcher.search(arr, target);
        return System.nanoTime() - start;
    }

    public void runAllExperiments() {
        int[] sizes = {10, 100, 1000};
        String[] labels = {"Small (10)", "Medium (100)", "Large (1000)"};

        System.out.println("=== SORTING EXPERIMENTS ===");
        System.out.printf("%-15s %-20s %-20s %-20s%n",
                "Size", "BubbleSort(rand)", "MergeSort(rand)", "BubbleSort(sorted)");

        for (int i = 0; i < sizes.length; i++) {
            int[] random = sorter.generateRandomArray(sizes[i]);
            int[] sorted = Arrays.copyOf(random, random.length);
            Arrays.sort(sorted);

            long bubbleRand   = measureSortTime(random, "basic");
            long mergeRand    = measureSortTime(random, "advanced");
            long bubbleSorted = measureSortTime(sorted, "basic");

            System.out.printf("%-15s %-20d %-20d %-20d%n",
                    labels[i], bubbleRand, mergeRand, bubbleSorted);
        }

        System.out.println("\n=== SEARCH EXPERIMENTS ===");
        System.out.printf("%-15s %-25s%n", "Size", "BinarySearch (ns)");

        for (int i = 0; i < sizes.length; i++) {
            int[] arr = sorter.generateRandomArray(sizes[i]);
            Arrays.sort(arr); // binary search требует сортировки
            int target = arr[sizes[i] / 2];
            long t = measureSearchTime(arr, target);
            System.out.printf("%-15s %-25d%n", labels[i], t);
        }
    }
}