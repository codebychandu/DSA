
/*
QuickSort: QuickSort is also a sorting technique that help to sort the arrays.

Quick Sort follows three main steps:
1. Select a Pivot.
2. Partition the array around the Pivot.
3. Recursively sort the left and right portions.


*/


import java.util.Scanner;

public class Quicksort {

    public static void quick(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quick(arr, low, pi - 1);
            quick(arr, pi + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = { 5, 26, 30, 2, 1, 8, 4 };

        quick(arr, 0, arr.length - 1);
        System.out.println();
        for (int i : arr) {
            System.out.print(i + " ");
        }

        sc.close();
    }
}
