// Geethika Jayasekara
// Programming Languages 3 - Searching and Sorting, 5 points

import java.util.Random;
import java.util.Scanner;

public class Main {

    private static final Scanner IN = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        while (true) {
            printMenu();
            if (!IN.hasNextLine()) {
                break;
            }
            String choice = IN.nextLine().trim();
            if (choice.equals("q") || choice.equals("Q")) {
                break;
            }
            if (choice.equals("1")) {
                runLinearSearch();
            } else if (choice.equals("2")) {
                runBinarySearch();
            } else if (choice.equals("3")) {
                runInsertionSort();
            } else if (choice.equals("4")) {
                runQuickSort();
            } else if (choice.equals("5")) {
                PerformanceTester.run();
                System.out.println();
            } else if (!choice.isEmpty()) {
                System.out.println("Choice " + choice + " not implemented.");
                System.out.println();
            }
        }
    }

    private static void printMenu() {
        System.out.println("Menu of Searching and Sorting Testbed.");
        System.out.println();
        System.out.println("1)   Linear searching");
        System.out.println("2)   Binary searching");
        System.out.println("3)   O(n^2) type of sorting");
        System.out.println("4)   O(n*log(n)) type of sorting");
        System.out.println("5)   Sorting performance");
        System.out.println();
        System.out.println("q/Q) Quit");
        System.out.println();
        System.out.print("Your choice:  ");
    }

    private static void runLinearSearch() {
        int[] data = listZeroToNine();
        System.out.print("In the list are values 0, ..., 9; which value would you like to search with linear search? ");
        Integer target = readInt();
        System.out.println();
        if (target != null && LinearSearch.contains(data, target)) {
            System.out.println("Found");
        } else if (target == null) {
            System.out.println("Please enter an integer.");
        } else {
            System.out.println("Not found");
        }
        System.out.println();
    }

    private static void runBinarySearch() {
        int[] data = listZeroToNine();
        System.out.print("In the list are values 0, ..., 9; which value would you like to search with binary search? ");
        Integer target = readInt();
        System.out.println();
        if (target != null && BinarySearch.contains(data, target)) {
            System.out.println("Found");
        } else if (target == null) {
            System.out.println("Please enter an integer.");
        } else {
            System.out.println("Not found");
        }
        System.out.println();
    }

    private static void runInsertionSort() {
        int[] data = randomTen();
        System.out.println();
        System.out.println("Data set before insertion sorting:");
        System.out.println(format(data));
        SortItem[] items = toItems(data);
        InsertionSort.sort(items);
        System.out.println();
        System.out.println("Data set after insertion sorting:");
        System.out.println(format(items));
        System.out.println();
    }

    private static void runQuickSort() {
        int[] data = randomTen();
        System.out.println();
        System.out.println("Data set before quicksort:");
        System.out.println(format(data));
        SortItem[] items = toItems(data);
        QuickSort.sort(items);
        System.out.println();
        System.out.println("Data set after quicksort:");
        System.out.println(format(items));
        System.out.println();
    }

    private static int[] listZeroToNine() {
        int[] data = new int[10];
        for (int i = 0; i < data.length; i++) {
            data[i] = i;
        }
        return data;
    }

    private static int[] randomTen() {
        int[] data = new int[10];
        for (int i = 0; i < data.length; i++) {
            data[i] = RANDOM.nextInt(200) - 100;
        }
        return data;
    }

    private static SortItem[] toItems(int[] data) {
        SortItem[] items = new SortItem[data.length];
        for (int i = 0; i < data.length; i++) {
            items[i] = new SortItem(data[i]);
        }
        return items;
    }

    private static String format(int[] data) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            if (i > 0) {
                line.append(' ');
            }
            line.append(data[i]);
        }
        return line.toString();
    }

    private static String format(SortItem[] data) {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            if (i > 0) {
                line.append(' ');
            }
            line.append(data[i].getValue());
        }
        return line.toString();
    }

    private static Integer readInt() {
        if (!IN.hasNextLine()) {
            return null;
        }
        String line = IN.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
