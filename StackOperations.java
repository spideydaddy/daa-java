import java.util.*;

public class StackOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] stack = new int[100];

        int top = -1;

        while (true) {

            int ch = sc.nextInt();

            switch (ch) {

                case 1:

                    int n = sc.nextInt();

                    top = -1;

                    for (int i = 0; i < n; i++) {

                        stack[++top] = sc.nextInt();
                    }

                    break;

                case 2:

                    for (int i = top; i >= 0; i--) {

                        System.out.print(stack[i] + " ");
                    }

                    System.out.println();

                    break;

                case 3:

                    int val = sc.nextInt();

                    stack[++top] = val;

                    break;

                case 4:

                    int s = sc.nextInt();

                    int found = 0;

                    for (int i = top; i >= 0; i--) {

                        if (stack[i] == s) {

                            found = 1;

                            break;
                        }
                    }

                    System.out.println(found);

                    break;

                case 5:

                    if (top != -1) {

                        top--;
                    }

                    break;

                case 6:

                    int pos = sc.nextInt();

                    int newVal = sc.nextInt();

                    stack[top - pos + 1] = newVal;

                    break;

                case 7:

                    int start = 0;
                    int end = top;

                    while (start < end) {

                        int temp = stack[start];
                        stack[start] = stack[end];
                        stack[end] = temp;

                        start++;
                        end--;
                    }

                    break;
            }
        }
    }
}