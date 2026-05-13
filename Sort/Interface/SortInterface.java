package Sort.Interface;

public interface SortInterface {
    /**
     * Sorts the given array of integers in ascending order.
     * Implementing classes must define the specific sorting algorithm logic.
     *
     * @param arr the array of integers to be sorted
     */
    public void sort(int[] arr);

    /**
     * swap function for swapping
     * @param arr the array in which the elements are to be swapped
     * @param i the index of the first element to be swapped
     * @param j the index of the second element to be swapped
     */
     default void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
