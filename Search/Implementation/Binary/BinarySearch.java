package Search.Implementation.Binary;

import Search.Interface.SearchInterface;

public class BinarySearch implements SearchInterface {

    /**
     * Searches for a target value within a sorted array using the Binary Search algorithm.
     *
     * @param arr    The sorted array of integers to be searched. Should not be null.
     * @param target The specific integer value to locate within the array.
     * @return       The zero-based index of the target if found; otherwise, -1.
     */
    @Override
    public int search(int[] arr, int target) {
        // Guard clause to handle null or empty arrays
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            // Calculates mid to avoid potential integer overflow
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1; // Discard left half
            } else {
                right = mid - 1; // Discard right half
            }
        }

        return -1; // Target not found
    }
}