package Sort.Implementation.Merge;

import Sort.Interface.SortInterface;

public class MergeSort implements SortInterface {

    /**
     * Sorts the given array in ascending order using the Merge Sort algorithm.
     *
     * @param arr The array of integers to be sorted. Should not be null.
     */
    @Override
    public void sort(int[] arr) {
        // Guard clause to prevent NullPointerException and handle empty/single-element arrays
        if (arr == null || arr.length <= 1) {
            return;
        }

        mergeSort(arr, 0, arr.length - 1);
    }

    /**
     * Recursively divides the array into halves and sorts them.
     *
     * @param arr   The array to be sorted.
     * @param left  The starting index of the sub-array to be sorted.
     * @param right The ending index of the sub-array to be sorted.
     */
    private void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            // Calculates mid to avoid potential integer overflow: same as (left + right) / 2
            int mid = left + (right - left) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    /**
     * Merges two sorted sub-arrays into a single sorted sub-array.
     *
     * @param arr   The main array containing the sub-arrays.
     * @param left  The starting index of the first sub-array.
     * @param mid   The ending index of the first sub-array.
     * @param right The ending index of the second sub-array.
     */
    private void merge(int[] arr, int left, int mid, int right) {
        // Sizes of two subarrays to be merged
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Create temp arrays
        int[] L = new int[n1];
        int[] R = new int[n2];

        // Copy data to temp arrays
        for (int i = 0; i < n1; i++)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;

        // Merge the temp arrays back into arr[left..right]
        while (i < n1 && j < n2)
            arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];

        // Copy the remaining elements of L[], if there are any
        while (i < n1)
            arr[k++] = L[i++];

        // Copy the remaining elements of R[], if there are any
        while (j < n2)
            arr[k++] = R[j++];
    }
}