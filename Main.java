import java.util.Arrays;

import Search.Implementation.Binary.BinarySearch;
import Search.Implementation.Lineaar.LinearSearch;
import Search.Interface.SearchInterface;
import Sort.Implementation.Bubble.BubbleSort;
import Sort.Implementation.Heap.HeapSort;
import Sort.Implementation.Insertion.InsertionSort;
import Sort.Implementation.Merge.MergeSort;
import Sort.Implementation.Quick.QuickSort;
import Sort.Implementation.Selection.SelectionSort;
import Sort.Interface.SortInterface;

public class Main {

	private static int testsRun = 0;
	private static int testsPassed = 0;

	public static void main(String[] args) {
		System.out.println("Searching Algorithms");
		runSearchTest("Linear Search - found", new LinearSearch(), new int[] {42, 7, 13, 7, 99}, 13, 2);
		runSearchTest("Linear Search - not found", new LinearSearch(), new int[] {42, 7, 13, 7, 99}, 100, -1);
		runSearchTest("Binary Search - found", new BinarySearch(), new int[] {1, 3, 5, 7, 9, 11, 13}, 7, 3);
		runSearchTest("Binary Search - not found", new BinarySearch(), new int[] {1, 3, 5, 7, 9, 11, 13}, 8, -1);

		System.out.println("\nSorting Algorithms");
		runSortTest("Bubble Sort - mixed array", new BubbleSort(), new int[] {5, 2, 9, 1, 5, 6});
		runSortTest("Bubble Sort - already sorted", new BubbleSort(), new int[] {1, 2, 3, 4, 5});

		runSortTest("Selection Sort - mixed array", new SelectionSort(), new int[] {5, 2, 9, 1, 5, 6});
		runSortTest("Selection Sort - reverse sorted", new SelectionSort(), new int[] {9, 7, 5, 3, 1});

		runSortTest("Insertion Sort - mixed array", new InsertionSort(), new int[] {5, 2, 9, 1, 5, 6});
		runSortTest("Insertion Sort - duplicates", new InsertionSort(), new int[] {4, 1, 3, 4, 2, 1});

		runSortTest("Merge Sort - mixed array", new MergeSort(), new int[] {5, 2, 9, 1, 5, 6});
		runSortTest("Merge Sort - empty array", new MergeSort(), new int[] {});

		runSortTest("Quick Sort - mixed array", new QuickSort(), new int[] {5, 2, 9, 1, 5, 6});
		runSortTest("Quick Sort - single element", new QuickSort(), new int[] {7});

		runSortTest("Heap Sort - mixed array", new HeapSort(), new int[] {5, 2, 9, 1, 5, 6});
		runSortTest("Heap Sort - already sorted", new HeapSort(), new int[] {1, 2, 3, 4, 5});

		System.out.println("\nSummary");
		System.out.printf("Tests passed: %d/%d%n", testsPassed, testsRun);

		if (testsPassed == testsRun) {
			System.out.println("All tests passed successfully.");
		} else {
			System.out.println("Some tests failed.");
		}
	}

	private static void runSearchTest(String label, SearchInterface searcher, int[] input, int target, int expected) {
		testsRun++;
		int actual = searcher.search(input, target);
		boolean passed = actual == expected;

		if (passed) {
			testsPassed++;
		}

		System.out.printf("target=%d | expected=%d | actual=%d%n",
				target,
				expected,
				actual);
	}

	private static void runSortTest(String label, SortInterface sorter, int[] input) {
		testsRun++;
		int[] workingCopy = Arrays.copyOf(input, input.length);
		int[] expected = Arrays.copyOf(input, input.length);
		Arrays.sort(expected);

		boolean passed;
		String errorMessage = null;

		try {
			sorter.sort(workingCopy);
			passed = Arrays.equals(workingCopy, expected);
		} catch (Exception ex) {
			passed = false;
			errorMessage = ex.getClass().getSimpleName() + ": " + ex.getMessage();
		}

		if (passed) {
			testsPassed++;
		}

		System.out.printf("input=%s | output=%s | expected=%s",
				Arrays.toString(input),
				passed || errorMessage == null ? Arrays.toString(workingCopy) : "<error>",
				Arrays.toString(expected));

		if (errorMessage != null) {
			System.out.printf(" | error=%s", errorMessage);
		}

		System.out.println();
	}
}

