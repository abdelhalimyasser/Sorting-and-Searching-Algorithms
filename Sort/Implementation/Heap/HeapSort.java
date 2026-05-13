package Sort.Implementation.Heap;

import Sort.Interface.SortInterface;

public class HeapSort implements SortInterface {

    /**
     * Sorts the given array in ascending order using the Heap Sort algorithm.
     * This method utilizes the default {@code swap} method provided by {@link SortInterface}.
     *
     * @param arr The array of integers to be sorted. Should not be null.
     */
    @Override
    public void sort(int[] arr) {
        if (arr == null || arr.length <= 1)
            return;

        int n = arr.length;

        // Build a maxheap
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        // One by one extract elements from heap
        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            heapify(arr, i, 0);
        }
    }

    /**
     * Maintains the max-heap property for a subtree rooted at index {@code i}.
     *
     * @param arr The array representing the heap.
     * @param n   The current size of the heap.
     * @param i   The index of the root node of the subtree to heapify.
     */
    private void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        // If left child is larger than root
        if (left < n && arr[left] > arr[largest])
            largest = left;

        // If right child is larger than largest so far
        if (right < n && arr[right] > arr[largest])
            largest = right;

        // If largest is not root
        if (largest != i) {
            swap(arr, i, largest);
            heapify(arr, n, largest);
        }
    }
}