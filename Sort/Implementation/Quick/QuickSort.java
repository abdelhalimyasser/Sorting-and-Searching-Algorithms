package Sort.Implementation.Quick;

import Sort.Interface.SortInterface;

public class QuickSort implements SortInterface {

    /**
     * Sorts the given array in ascending order using the Quick Sort algorithm.
     *
     * @param arr The array of integers to be sorted. Should not be null.
     */
    @Override
    public void sort(int[] arr) {
        // Guard clause to prevent NullPointerException and handle empty/single-element arrays
        if (arr == null || arr.length <= 1) {
            return;
        }

        // Call the recursive quickSort function
        quickSort(arr, 0, arr.length - 1);
    }

    /**
     * The main recursive function that implements QuickSort.
     *
     * @param arr  The array to be sorted.
     * @param low  The starting index of the partition to be sorted.
     * @param high The ending index of the partition to be sorted.
     */
    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // pi is the partitioning index, arr[pi] is now at its correct place
            int pi = partition(arr, low, high);

            // Recursively sort elements before partition and after partition
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    /**
     * Takes the last element as pivot, places the pivot element at its correct
     * position in the sorted array, and places all smaller elements to the left of
     * the pivot and all greater elements to the right.
     * This implementation uses the Lomuto partition scheme.
     *
     * @param arr  The array to be partitioned.
     * @param low  The starting index for the partition.
     * @param high The ending index for the partition (used as the pivot).
     * @return     The index position of the correctly placed pivot.
     */
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1; // Index of smaller element

        // Rearrange elements based on the pivot
        for (int j = low; j < high; j++) {
            // If current element is smaller than or equal to pivot
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }

        // Place the pivot in its correct position
        swap(arr, i + 1, high);
        return i + 1;
    }
}