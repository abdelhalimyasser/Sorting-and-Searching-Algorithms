# **Algorthmis: Sorting & Searching Algorithms in Java**

**A clean Java collection of well-documented searching and sorting algorithms.**

This repository showcases classic data-structure and algorithm implementations in Java, with a strong emphasis on readability, reusable interfaces, and detailed Javadocs. Each algorithm is documented with its core idea, performance characteristics, and practical notes so the codebase can serve both as a learning resource and as a reference implementation.

## Table of Contents

- [Overview](#overview)
- [Project Structure](#project-structure)
- [Searching Algorithms](#searching-algorithms)
  - [Linear Search](#linear-search)
  - [Binary Search](#binary-search)
- [Sorting Algorithms](#sorting-algorithms)
  - [Bubble Sort](#bubble-sort)
  - [Selection Sort](#selection-sort)
  - [Insertion Sort](#insertion-sort)
  - [Merge Sort](#merge-sort)
  - [Quick Sort](#quick-sort)
  - [Heap Sort](#heap-sort)
- [Author](#author)

## Overview

This project contains:

- **Searching algorithms** for locating values in integer arrays.
- **Sorting algorithms** for arranging integer arrays in ascending order.
- Shared **interfaces** that provide a consistent contract across implementations.

The code is intentionally simple, educational, and easy to extend. It is a good starting point for comparing algorithmic trade-offs such as time complexity, auxiliary space usage, and stability.

## Project Structure

```text
Algorthmis/
├── Main.java
├── Search/
│   ├── Interface/
│   │   └── SearchInterface.java
│   └── Implementation/
│       ├── Binary/
│       │   └── BinarySearch.java
│       └── Lineaar/
│           └── LinearSearch.java
└── Sort/
    ├── Interface/
    │   └── SortInterface.java
    └── Implementation/
        ├── Bubble/
        │   └── BubbleSort.java
        ├── Heap/
        │   └── HeapSort.java
        ├── Insertion/
        │   └── InsertionSort.java
        ├── Merge/
        │   └── MergeSort.java
        ├── Quick/
        │   └── QuickSort.java
        └── Selection/
            └── SelectionSort.java
```

## Searching Algorithms

### Linear Search

**Description:**

Linear Search, also known as sequential search, checks each element in the array one by one until it finds the target or reaches the end of the list.

**Complexities:**

| Metric | Complexity |
| --- | --- |
| Worst-case time | `O(n)` |
| Average-case time | `O(n)` |
| Best-case time | `O(1)` |
| Space complexity | `O(1)` |

**Notes:**

- Works on **unsorted** or sorted arrays.
- Returns the **zero-based index** of the target, or `-1` if the target is not found.

### Binary Search

**Description:**

Binary Search finds a target in a **sorted ascending array** by repeatedly halving the search range until the element is found or the range becomes empty.

**Complexities:**

| Metric | Complexity |
| --- | --- |
| Worst-case time | `O(log n)` |
| Average-case time | `O(log n)` |
| Best-case time | `O(1)` |
| Space complexity | `O(1)` |

**Notes:**

- The input array must be **sorted in ascending order**.
- Returns the **zero-based index** of the target, or `-1` if the target is not found.
- Uses an iterative approach with a mid-point calculation that avoids integer overflow.

## Sorting Algorithms

### Bubble Sort

**Description:**

Bubble Sort repeatedly compares adjacent elements and swaps them when they are out of order. After each pass, the largest unsorted value “bubbles” toward the end of the array.

**Complexities:**

| Metric | Complexity |
| --- | --- |
| Worst-case time | `O(n^2)` |
| Average-case time | `O(n^2)` |
| Best-case time | `O(n)` |
| Space complexity | `O(1)` |

**Stability:**

- **Stable**

### Selection Sort

**Description:**

Selection Sort grows a sorted region from left to right by repeatedly selecting the smallest element from the unsorted portion and placing it at the beginning of that portion.

**Complexities:**

| Metric | Complexity |
| --- | --- |
| Worst-case time | `O(n^2)` |
| Average-case time | `O(n^2)` |
| Best-case time | `O(n^2)` |
| Space complexity | `O(1)` |

**Stability:**

- **Not stable**
- Swapping non-adjacent elements can change the relative order of equal values.

### Insertion Sort

**Description:**

Insertion Sort builds the final sorted array one element at a time. It is especially effective for small arrays and for data that is already partially sorted.

**Complexities:**

| Metric | Complexity |
| --- | --- |
| Worst-case time | `O(n^2)` |
| Average-case time | `O(n^2)` |
| Best-case time | `O(n)` |
| Space complexity | `O(1)` |

**Stability:**

- **Stable**

### Merge Sort

**Description:**

Merge Sort uses a divide-and-conquer strategy: it recursively splits the array into smaller subarrays, sorts those subarrays, and then merges them back together into a fully sorted result.

**Complexities:**

| Metric | Complexity |
| --- | --- |
| Worst-case time | `O(n log n)` |
| Average-case time | `O(n log n)` |
| Best-case time | `O(n log n)` |
| Space complexity | `O(n)` |

**Stability:**

- **Stable**

### Quick Sort

**Description:**

Quick Sort chooses a pivot element, partitions the array into values smaller than and greater than the pivot, and then recursively sorts the partitions.

**Complexities:**

| Metric | Complexity |
| --- | --- |
| Worst-case time | `O(n^2)` |
| Average-case time | `O(n log n)` |
| Best-case time | `O(n log n)` |
| Space complexity | `O(log n)` on average, `O(n)` in the worst case |

**Stability:**

- **Not stable**

### Heap Sort

**Description:**

Heap Sort is based on a binary heap. It first builds a max-heap and then repeatedly extracts the largest element, shrinking the heap until the array is sorted.

**Complexities:**

| Metric | Complexity |
| --- | --- |
| Worst-case time | `O(n log n)` |
| Average-case time | `O(n log n)` |
| Best-case time | `O(n log n)` |
| Space complexity | `O(1)` |

**Stability:**

- **Not stable**