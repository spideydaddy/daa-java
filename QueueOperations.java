import java.util.*;

public class QueueOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] queue = new int[100];

        int front = -1;
        int rear = -1;

        while (true) {

            System.out.println("\n1.Create");
            System.out.println("2.Display");
            System.out.println("3.Enqueue");
            System.out.println("4.Search");
            System.out.println("5.Dequeue");
            System.out.println("6.Update");
            System.out.println("7.Reverse");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:

                    int n = sc.nextInt();

                    front = 0;
                    rear = n - 1;

                    for (int i = 0; i < n; i++) {
                        queue[i] = sc.nextInt();
                    }

                    break;

                case 2:

                    for (int i = front; i <= rear; i++) {
                        System.out.print(queue[i] + " ");
                    }

                    System.out.println();

                    break;

                case 3:

                    int val = sc.nextInt();

                    if (front == -1) {
                        front = 0;
                    }

                    rear++;

                    queue[rear] = val;

                    break;

                case 4:

                    int s = sc.nextInt();

                    int found = 0;

                    for (int i = front; i <= rear; i++) {

                        if (queue[i] == s) {

                            System.out.println("Found");

                            found = 1;

                            break;
                        }
                    }

                    if (found == 0) {
                        System.out.println("Not found");
                    }

                    break;

                case 5:

                    if (front <= rear) {

                        front++;
                    }

                    break;

                case 6:

                    int pos = sc.nextInt();

                    int newVal = sc.nextInt();

                    queue[front + pos - 1] = newVal;

                    break;

                case 7:

                    int start = front;
                    int end = rear;

                    while (start < end) {

                        int temp = queue[start];
                        queue[start] = queue[end];
                        queue[end] = temp;

                        start++;
                        end--;
                    }

                    break;

                default:

                    System.out.println("Invalid");
            }
        }
    }
}