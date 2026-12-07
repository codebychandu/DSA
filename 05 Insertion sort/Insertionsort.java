
/*
Insertion sort = Insertion sort bhi comparision karke sort karne ka trika hai, jisme 'i' 0'th se nhi balki 1st index se comparision karke suru kiya jata hai sabse pahle 1st index wala 0'th index se compare karta hai agar chhota huaa to 1st index wala element ko 0'th index pr insert kar dega esme swap nhi hota hai esme insert kiya jata hai then again 2nd index ko check karega usko 0th or 1st dono se compare karega or jaha bhi correct place mila waha insert kar dega ...


ex: 
index: 0 1 2 3 4
arr: 4 3 2 5 1 
1st iteration: 3 4 2 5 1
2st iteration: 2 3 4 5 1
3st iteration: 2 3 4 5 1
4st iteration: 1 2 3 4 5 
*/

import java.util.Scanner;

public class Insertionsort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of Array: ");
        int a = sc.nextInt();
        int[] arr = new int[a];
        System.out.println("Enter the All Array element: ");
        for (int i = 0; i < a; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Before Sorting");
        for (int i : arr) {
            System.out.print(i + " ");
        }

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        System.out.println();
        System.out.println("After Sorting: ");
        for (int i : arr) {
            System.out.print(i + " ");
        }
        sc.close();
    }
}