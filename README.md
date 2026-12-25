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

## Author

Geethika Jayasekara
