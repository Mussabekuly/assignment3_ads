import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Sorter sorter = new Sorter();
        Searcher searcher = new Searcher();
        Experiment experiment = new Experiment();

        System.out.println("--- Demo: Small array (10 elements) ---");
        int[] small = sorter.generateRandomArray(10);
        System.out.print("Before: "); sorter.printArray(small);
        sorter.basicSort(small);
        System.out.print("After Bubble Sort: "); sorter.printArray(small);

        int[] small2 = sorter.generateRandomArray(10);
        sorter.advancedSort(small2);
        System.out.print("After Merge Sort:  "); sorter.printArray(small2);

        int idx = searcher.search(small, small[5]);
        System.out.println("Binary Search found index: " + idx);

        System.out.println("\n--- Full Experiments ---");
        experiment.runAllExperiments();
    }
}