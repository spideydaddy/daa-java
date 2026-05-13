import java.util.*;

public class ArrayOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[100];

        int size = 0;

        while (true) {

            int ch = sc.nextInt();

            switch (ch) {

                case 1:

                    size = sc.nextInt();

                    for (int i = 0; i < size; i++) {

                        arr[i] = sc.nextInt();
                    }

                    break;

                case 2:

                    for (int i = 0; i < size; i++) {

                        System.out.print(arr[i] + " ");
                    }

                    System.out.println();

                    break;

                case 3:

                    int pos = sc.nextInt();

                    int val = sc.nextInt();

                    for (int i = size; i > pos; i--) {

                        arr[i] = arr[i - 1];
                    }

                    arr[pos] = val;

                    size++;

                    break;

                case 4:

                    int s = sc.nextInt();

                    int found = 0;

                    for (int i = 0; i < size; i++) {

                        if (arr[i] == s) {

                            found = 1;

                            break;
                        }
                    }

                    System.out.println(found);

                    break;

                case 5:

                    int d = sc.nextInt();

                    for (int i = d; i < size - 1; i++) {

                        arr[i] = arr[i + 1];
                    }

                    size--;

                    break;

                case 6:

                    int u = sc.nextInt();

                    int newVal = sc.nextInt();

                    arr[u] = newVal;

                    break;

                case 7:

                    int start = 0;

                    int end = size - 1;

                    while (start < end) {

                        int temp = arr[start];
                        arr[start] = arr[end];
                        arr[end] = temp;

                        start++;
                        end--;
                    }

                    break;
            }
        }
    }
}