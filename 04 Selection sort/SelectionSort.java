
/*
Selection Sort:  esme kya hota hai ki jo bhi array list hai tere paas usme se sabse chhota find karega or usko 0'th index se swap kar dega then again loop chalayega fir 2nd chhota element find karega or usko 1st index se swap kar dega ...

its time complexity is O(n²) and space complexity is O(1).

*/

import java.util.Scanner;

public class SelectionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Size of Array: ");
        int a = sc.nextInt();
        int[] arr = new int[a];
        System.out.print("Enter the All Array Element: ");
        for (int i = 0; i < a; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Before Sorting: ");
        for (int i : arr) {
            System.out.print(i + " ");
        }
        int temp = 0;
        int minIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[minIndex] > arr[j]) {
                    minIndex = j;
                }
            }
            temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        System.out.println();
        System.out.println("After Sorting: ");
        for (int i : arr) {
            System.out.print(i + " ");
        }

        sc.close();

    }
}
