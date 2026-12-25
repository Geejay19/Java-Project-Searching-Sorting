# Searching and Sorting Testbed

A menu-driven Java console application that demonstrates classic searching and sorting algorithms and compares the performance of O(n²) and O(n log n) sorts.

Built as the final project for the Programming Languages 3 course at Tampere University of Applied Sciences (TAMK).

## Features

| Menu choice | Function | What it does |
|:-----------:|----------|--------------|
| `1` | Linear search | Searches the values 0–9 for a number you enter |
| `2` | Binary search | Performs the same search by repeatedly halving the sorted list |
| `3` | O(n²) sorting | Sorts ten random integers with insertion sort and shows them before and after |
| `4` | O(n log n) sorting | Sorts ten random integers with quicksort and shows them before and after |
| `5` | Sorting performance | Measures comparisons and running time of five sorting algorithms |
| `q` / `Q` | Quit | Exits the application |

Each function can be run any number of times, and runs do not affect each other.

## Getting started

### Requirements

- JDK 11 or newer
- No external libraries

### Run from a terminal

In the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

### Run in IntelliJ IDEA

1. Choose **File → Open** and select the project folder.
2. If prompted, trust the project and select a JDK.
3. Open `src/Main.java` and run the `main` method.

## Example

```text
Menu of Searching and Sorting Testbed.

1)   Linear searching
2)   Binary searching
3)   O(n^2) type of sorting
4)   O(n*log(n)) type of sorting
5)   Sorting performance

q/Q) Quit

Your choice:  4

Data set before quicksort:
12 -87 45 3 99 -14 60 -52 0 27

Data set after quicksort:
-87 -52 -14 0 3 12 27 45 60 99
```

## Algorithms

| Algorithm | Average time | Worst time | Extra space | Used in |
|-----------|:------------:|:----------:|:-----------:|---------|
| Linear search | O(n) | O(n) | O(1) | Choice 1 |
| Binary search | O(log n) | O(log n) | O(1) | Choice 2 |
| Bubble sort | O(n²) | O(n²) | O(1) | Choice 5 |
| Selection sort | O(n²) | O(n²) | O(1) | Choice 5 |
| Insertion sort | O(n²) | O(n²) | O(1) | Choices 3 and 5 |
| Merge sort | O(n log n) | O(n log n) | O(n) | Choice 5 |
| Quicksort (random pivot) | O(n log n) | O(n²) | O(log n) | Choices 4 and 5 |

## Performance comparison

Choice 5 sorts random data sets of 1,000 to 10,000 items in steps of 1,000. Every algorithm receives a copy of the same data, so the results are directly comparable.

- **Comparisons** are counted inside `SortItem.compareTo` using a counter shared by all items, which is reset before each sort.
- **Time** is measured with `System.nanoTime()` around the sort call only and reported in whole milliseconds.

Results from one run with 10,000 items:

| Algorithm | Comparisons | Time (ms) |
|-----------|------------:|----------:|
| Bubble sort | 49,995,000 | 172 |
| Selection sort | 49,995,000 | 28 |
| Insertion sort | 25,234,128 | 27 |
| Quicksort | 150,342 | 0 |
| Merge sort | 120,377 | 1 |

Times depend on the machine and the Java runtime, and a value of `0` means the sort took less than one millisecond. Comparison counts for bubble sort and selection sort are always n(n−1)/2; the other counts vary with the random data.

## Project structure

```text
src/
├── Main.java               Menu and user interaction
├── LinearSearch.java       Linear search
├── BinarySearch.java       Binary search
├── BubbleSort.java         Bubble sort
├── SelectionSort.java      Selection sort
├── InsertionSort.java      Insertion sort
├── MergeSort.java          Merge sort
├── QuickSort.java          Quicksort
├── SortItem.java           Data item that counts comparisons
└── PerformanceTester.java  Performance measurements
```

## What each program file does

### `Main.java`

The entry point of the application. It prints the menu, reads your choice and runs the matching function, repeating until you enter `q` or `Q` (or the input ends). It also builds the data for each run: the list 0–9 for the searches, and ten random integers from -100 to 99 for choices 3 and 4. Input is checked as follows:

- A search value that is not an integer prints `Please enter an integer.`
- An unknown menu choice prints `Choice <input> not implemented.`
- An empty menu choice simply shows the menu again.

### `LinearSearch.java`

Checks the items one by one from left to right and returns `true` as soon as it finds the value. If it reaches the end of the list, it returns `false`. The data does not need to be sorted.

### `BinarySearch.java`

Works on a sorted list. It looks at the middle item and, if that is not the value, discards the half that cannot contain it. This repeats until the value is found or nothing is left to search.

### `BubbleSort.java`

Compares neighbouring items and swaps them when they are in the wrong order. After each pass, the largest remaining item has moved to its final place at the end. It always completes every pass, even if the list is already sorted.

### `SelectionSort.java`

Finds the smallest item in the unsorted part of the list and swaps it into the next position. It makes many comparisons but at most one swap per pass.

### `InsertionSort.java`

Grows a sorted section at the start of the list. Each new item is compared with the items to its left, larger items are shifted one step right, and the new item is placed in the gap. It does less work when the data is already nearly sorted.

### `MergeSort.java`

Splits the list in half, sorts each half recursively and merges the two sorted halves. It uses a helper array during merging.

### `QuickSort.java`

Picks a random pivot, moves smaller items to its left and the others to its right, then sorts both sides recursively. The random pivot means an already sorted list does not trigger the slow O(n²) case.

### `SortItem.java`

Wraps one `long` value and implements `Comparable`. Every call to `compareTo` increases a static counter, which lets the program count the comparisons each sorting algorithm makes.

### `PerformanceTester.java`

Runs choice 5. For each size from 1,000 to 10,000, it creates random data, gives each of the five sorting algorithms its own copy, and records the comparison count and elapsed time. It then prints two result rows per algorithm: one for comparisons and one for milliseconds.

## Author

Geethika Jayasekara
