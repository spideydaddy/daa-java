import java.util.Scanner;

public class DoublyLinkedList {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node head = null;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n1.Create");
            System.out.println("2.Display");
            System.out.println("3.Insert");
            System.out.println("4.Search");
            System.out.println("5.Delete");
            System.out.println("6.Update");
            System.out.println("7.Reverse");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:

                    System.out.print("Enter number of elements: ");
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
                            newNode.prev = tail;
                            tail = newNode;
                        }
                    }

                    break;

                case 2:

                    Node temp = head;

                    while (temp != null) {
                        System.out.print(temp.data + " <-> ");
                        temp = temp.next;
                    }

                    System.out.println("NULL");

                    break;

                case 3:

                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();

                    System.out.print("Enter value: ");
                    int val = sc.nextInt();

                    Node newNode = new Node(val);

                    if (pos == 1) {

                        newNode.next = head;

                        if (head != null) {
                            head.prev = newNode;
                        }

                        head = newNode;

                    } else {

                        temp = head;

                        for (int i = 1; i < pos - 1; i++) {
                            temp = temp.next;
                        }

                        newNode.next = temp.next;
                        newNode.prev = temp;

                        if (temp.next != null) {
                            temp.next.prev = newNode;
                        }

                        temp.next = newNode;
                    }

                    break;

                case 4:

                    System.out.print("Enter value to search: ");
                    int s = sc.nextInt();

                    temp = head;

                    int found = 0;
                    int index = 1;

                    while (temp != null) {

                        if (temp.data == s) {
                            System.out.println("Found at position " + index);
                            found = 1;
                            break;
                        }

                        temp = temp.next;
                        index++;
                    }

                    if (found == 0) {
                        System.out.println("Not found");
                    }

                    break;

                case 5:

                    System.out.print("Enter position to delete: ");
                    int d = sc.nextInt();

                    if (d == 1) {

                        head = head.next;

                        if (head != null) {
                            head.prev = null;
                        }

                    } else {

                        temp = head;

                        for (int i = 1; i < d; i++) {
                            temp = temp.next;
                        }

                        if (temp.next != null) {
                            temp.next.prev = temp.prev;
                        }

                        temp.prev.next = temp.next;
                    }

                    break;

                case 6:

                    System.out.print("Enter position: ");
                    int u = sc.nextInt();

                    System.out.print("Enter new value: ");
                    int newVal = sc.nextInt();

                    temp = head;

                    for (int i = 1; i < u; i++) {
                        temp = temp.next;
                    }

                    temp.data = newVal;

                    break;

                case 7:

                    Node curr = head;
                    Node t = null;

                    while (curr != null) {

                        t = curr.prev;
                        curr.prev = curr.next;
                        curr.next = t;

                        curr = curr.prev;
                    }

                    if (t != null) {
                        head = t.prev;
                    }

                    System.out.println("Reversed");

                    break;

                default:

                    System.out.println("Invalid choice");
            }
        }
    }
}