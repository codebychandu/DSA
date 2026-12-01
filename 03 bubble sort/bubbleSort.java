
/* bubbleSort = This is the process to sort the array by swaping process one by one moving to last element
*/
import java.util.Scanner;

public class bubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = { 2, 3, 4, 3, 6, 1 };
        int size = num.length;
        System.out.println("Before Sorting: ");
        for (int i : num) {
            System.out.print(i + " ");
        }

        boolean swap;
        for (int i = 0; i < size-1; i++) {
            swap = false;
            for (int j = 0; j < size-i-1; j++) {
                if(num[j]>num[j+1]){
                    int temp = num[j];
                    num[j] = num[j+1];
                    num[j+1] =temp;
                    swap = true;
                }
            }
            if(!swap){
                break;
            }
        }

        System.out.println();
        System.out.println("After Sorting: ");
        for (int i : num) {
            System.out.print(i + " ");
        }

        sc.close();
    }

}
