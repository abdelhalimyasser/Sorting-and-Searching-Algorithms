package Sort.Implementation.Selection;

import Sort.Interface.SortInterface;

public class SelectionSort implements SortInterface {

    /**
     * Sorts the given array in ascending order using the Selection Sort algorithm.
     * This method utilizes the default {@code swap} method provided by {@link SortInterface}.
     *
     * @param arr The array of integers to be sorted. Should not be null.
     */
    @Override
    public void sort(int[] arr) {
        // Guard clause to prevent NullPointerException and handle empty/single-element arrays
        if (arr == null || arr.length <= 1) {
            return;
        }

        int n = arr.length;

        // One by one move boundary of unsorted subarray
        for (int i = 0; i < n - 1; i++) {
            // Find the minimum element in unsorted array
            int min_idx = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                }
            }

            // Swap the found minimum element with the first element of the unsorted part
            // Optimization: Only swap if a new minimum was actually found
            if (min_idx != i) {
                swap(arr, min_idx, i);
            }
        }
    }
}