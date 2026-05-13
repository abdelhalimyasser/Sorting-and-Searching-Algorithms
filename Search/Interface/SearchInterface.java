package Search.Interface;

public interface SearchInterface {
    /**
     * @param arr array of integers to search through
     * @param target the integer value to search for in the array
     * @return the index of the target if found, or -1 if not found.
     */
    int search(int[] arr, int target);
}
