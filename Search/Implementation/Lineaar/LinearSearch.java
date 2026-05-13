package Search.Implementation.Lineaar;

import Search.Interface.SearchInterface;

public class LinearSearch implements SearchInterface {

    /**
     * Searches for a target value within an array using the Linear Search algorithm.
     *
     * @param arr    The array of integers to be searched. Should not be null.
     * @param target The specific integer value to locate within the array.
     * @return       The zero-based index of the target if found; otherwise, -1.
     */
    @Override
    public int search(int[] arr, int target) {
        // Guard clause to handle null arrays and prevent NullPointerException
        if (arr == null) {
            return -1;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }

        return -1; // Target not found
    }
}