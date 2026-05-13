package Sort.Implementation.Insertion;

import Sort.Interface.SortInterface;

public class InsertionSort implements SortInterface {

    /**
     * Sorts the given array in ascending order using the Insertion Sort algorithm.
     *
     * @param arr The array of integers to be sorted. Should not be null.
     */
    @Override
    public void sort(int[] arr) {
        if (arr == null || arr.length <= 1)
            return;

        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int temp = arr[i];
            int j = i - 1;

            // Move elements of arr[0..i-1] that are greater than temp
            // to one position ahead of their current position
            while (j >= 0 && arr[j] > temp) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = temp;
        }
    }
}