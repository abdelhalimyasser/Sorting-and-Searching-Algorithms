package Sort.Implementation.Bubble;

import Sort.Interface.SortInterface;

public class BubbleSort implements SortInterface {
    /**
     * Sorts the given array in ascending order using the Bubble Sort algorithm.
     * This method utilizes the default {@code swap} method provided by {@link SortInterface}.
     *
     * @param arr The array of integers to be sorted. Should not be null.
     */
    @Override
    public void sort(int[] arr) {
        int n = arr.length;

        // Traverse through all array elements
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j] > arr[j + 1])
                    swap(arr, j, j + 1);
    }
}
