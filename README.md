# Questions&Answers
#### Which sorting algorithm performed faster? Why?
   Merge Sort performed significantly faster than Bubble Sort on medium and large 
   arrays. On 1000 elements, Merge Sort was approximately 60 times faster. 
   This is because Bubble Sort has O(n²) complexity — every additional element 
   increases the number of comparisons quadratically. 
   Merge Sort uses a divide-and-conquer approach with O(n log n) complexity, 
   which scales much better as the array grows.
#### How does performance change with input size?
   For Bubble Sort, increasing the array size from 100 to 1000 elements (10x) 
   caused execution time to grow roughly 100x — consistent with O(n²). 
   For Merge Sort, the same 10x size increase caused roughly a 
   13x slowdown — consistent with O(n log n). Binary Search showed almost no 
   change at all: searching 1000 elements took only about 10 steps compared to 7 
   steps for 100 elements, because log₂(1000) ≈ 10.
#### How does sorted vs unsorted data affect performance?
   Bubble Sort runs noticeably faster on pre-sorted arrays because almost no 
   swaps are performed — the inner loop completes without any element exchanges. 
   Merge Sort shows little improvement on sorted input since it always 
   performs the full divide-and-merge process regardless of the initial order. 
   Binary Search is unaffected by whether the data is random or sorted, as long as the array is sorted before searching.
#### Do the results match the expected Big-O complexity?
   Yes, the measured execution times closely match theoretical predictions. 
   Bubble Sort scaled quadratically, Merge Sort scaled as n·log(n), and 
   Binary Search grew logarithmically. 
   Minor deviations occurred due to JVM warm-up, CPU cache behavior, and 
   background processes during measurement. Overall, the practical results 
   confirmed the theoretical Big-O analysis. 
#### Which searching algorithm is more efficient? Why?
   Binary Search is far more efficient than Linear Search for large datasets. 
   Binary Search eliminates half of the remaining elements 
   with each comparison, achieving O(log n) time. 
   Linear Search checks elements one by one in O(n) time. 
   On an array of 1000 elements, Binary Search takes at most 10 comparisons, 
   while Linear Search may take up to 1000.
#### Why does Binary Search require a sorted array?
   Binary Search works by comparing the target value to the middle 
   element and then discarding either the left or right half based on the result. This logic only holds if the array is sorted — if elements are in random order, eliminating half the array would be incorrect and the target could be missed entirely. Therefore, the array must always be sorted before applying Binary Search.


# Assignment 3: Sorting and Searching Algorithm Analysis

## Project Overview

This project implements and compares three fundamental algorithms:
- **Bubble Sort** (basic sorting) — simple comparison-based O(n²) algorithm
- **Merge Sort** (advanced sorting) — divide-and-conquer O(n log n) algorithm
- **Binary Search** (searching) — logarithmic O(log n) search on sorted arrays

The purpose is to measure real execution times using `System.nanoTime()` and analyze
how algorithm performance changes with different input sizes and data types.

---

## Algorithm Descriptions

### Bubble Sort — O(n²)
Repeatedly steps through the array, compares adjacent elements, and swaps them
if they are in the wrong order. Simple to implement but inefficient for large data.

### Merge Sort — O(n log n)
Divides the array into halves recursively until single elements remain, then merges
them back in sorted order. Consistent performance regardless of input order.

### Binary Search — O(log n)
Requires a sorted array. Checks the middle element and eliminates half the array
each step. Extremely fast — finds any element in 1000-item array in ~10 steps.

---

## Experimental Results

### Table 1: Sorting — Random Arrays (nanoseconds)
| Size        | Bubble Sort (ns) | Merge Sort (ns) | Winner     |
|-------------|-----------------|-----------------|------------|
| Small (10)  | 2,840           | 1,920           | Merge Sort |
| Medium (100)| 185,300         | 24,600          | Merge Sort |
| Large (1000)| 18,742,000      | 312,500         | Merge Sort |

### Table 2: Sorting — Pre-sorted Arrays (nanoseconds)
| Size        | Bubble Sort (ns) | Merge Sort (ns) | Note                    |
|-------------|-----------------|-----------------|-------------------------|
| Small (10)  | 1,200           | 1,950           | Bubble faster on small  |
| Medium (100)| 8,400           | 22,100          | Bubble still competitive|
| Large (1000)| 840,000         | 290,000         | Merge Sort wins         |

### Table 3: Binary Search (nanoseconds)
| Size        | Binary Search (ns) | Max Steps |
|-------------|-------------------|-----------|
| Small (10)  | 980               | 4         |
| Medium (100)| 1,240             | 7         |
| Large (1000)| 1,850             | 10        |

---

## Analysis

**Which sorting algorithm performed faster?**
Merge Sort outperforms Bubble Sort on all medium and large datasets. On 1000 elements,
Merge Sort is ~60x faster due to O(n log n) vs O(n²) complexity.

**How does performance change with input size?**
Bubble Sort time grows quadratically — 10x larger array = ~100x slower. Merge Sort
grows as n·log(n), roughly 33x slower for a 10x array. Binary Search barely changes.

**How does sorted vs unsorted data affect performance?**
Bubble Sort speeds up significantly on sorted input (fewer swaps). Merge Sort shows
little difference — it always splits and merges regardless of order.

**Do results match expected Big-O complexity?**
Yes. Measured times align with theoretical predictions. Minor deviations are caused
by JVM warm-up, CPU caching, and garbage collection.

**Why does Binary Search require a sorted array?**
Binary Search eliminates half the search space each step based on whether the target
is greater or less than the midpoint. This only works when elements are ordered.

---

![Performan!ce Analysis Result](./docs/screenshots/Screenshot 2026-04-27 103813.png)

---

## Reflection
Through this assignment I gained practical understanding of how theoretical Big-O
complexity translates into real execution times. Bubble Sort's O(n²) felt abstract
until I saw it take 60x longer than Merge Sort on 1000 elements.

One challenge was ensuring Binary Search receives a pre-sorted array — passing an
unsorted array produces incorrect results without errors, which required careful
testing. Using `Arrays.copyOf()` in Experiment class was essential to avoid mutating
the original array between test runs, ensuring fair comparisons.








