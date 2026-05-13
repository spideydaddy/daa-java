import java.util.*;

public class SinglyLinkedList {

    static class Node {

        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Node head = null;

        while (true) {

            int ch = sc.nextInt();

            switch (ch) {

                case 1:

                    int n = sc.nextInt();

                    head = null;

                    Node tail = null;

                    for (int i = 0; i < n; i++) {

                        int val = sc.nextInt();

                        Node newNode = new Node(val);

                        if (head == null) {

                            head = newNode;
                            tail = newNode;

                        } else {

                            tail.next = newNode;
                            tail = newNode;
                        }
                    }

                    break;

                case 2:

                    Node temp = head;

                    while (temp != null) {

                        System.out.print(temp.data + " ");

                        temp = temp.next;
                    }

                    System.out.println();

                    break;

                case 3:

                    int pos = sc.nextInt();

                    int val = sc.nextInt();

                    Node newNode = new Node(val);

                    if (pos == 1) {

                        newNode.next = head;
                        head = newNode;

                    } else {

                        temp = head;

                        for (int i = 1; i < pos - 1; i++) {

                            temp = temp.next;
                        }

                        newNode.next = temp.next;

                        temp.next = newNode;
                    }

                    break;

                case 4:

                    int s = sc.nextInt();

                    temp = head;

                    int found = 0;

                    while (temp != null) {

                        if (temp.data == s) {

                            found = 1;

                            break;
                        }

                        temp = temp.next;
                    }

                    System.out.println(found);

                    break;

                case 5:

                    int d = sc.nextInt();

                    if (d == 1) {

                        head = head.next;

                    } else {

                        temp = head;

                        for (int i = 1; i < d - 1; i++) {

                            temp = temp.next;
                        }

                        temp.next = temp.next.next;
                    }

                    break;

                case 6:

                    int u = sc.nextInt();

                    int newVal = sc.nextInt();

                    temp = head;

                    for (int i = 1; i < u; i++) {

                        temp = temp.next;
                    }

                    temp.data = newVal;

                    break;

                case 7:

                    Node prev = null;
                    Node curr = head;
                    Node next;

                    while (curr != null) {

                        next = curr.next;
                        curr.next = prev;
                        prev = curr;
                        curr = next;
                    }

                    head = prev;

                    break;
            }
        }
    }
}