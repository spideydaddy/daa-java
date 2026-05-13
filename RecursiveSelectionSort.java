import java.util.*;

public class RecursiveSelectionSort {

    static int findMin(int[] arr, int start, int n) {

        int min = start;

        for (int i = start + 1; i < n; i++) {

            if (arr[i] < arr[min]) {

                min = i;
            }
        }

        return min;
    }

    static void selectionSort(int[] arr, int index, int n) {

        if (index == n) {
            return;
        }

        int min = findMin(arr, index, n);

        int temp = arr[index];
        arr[index] = arr[min];
        arr[min] = temp;

        selectionSort(arr, index + 1, n);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {

            arr[i] = sc.nextInt();
        }

        selectionSort(arr, 0, n);

        for (int i = 0; i < n; i++) {

            System.out.print(arr[i] + " ");
        }
    }
}