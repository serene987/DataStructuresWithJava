
import java.util.Scanner;

// Node class
class Node {
    int data;
    Node link;
}

// Linked List class
class LinkedList {
    Node head;

    // Append at end
    public void append(int no) {
        Node N = new Node();
        N.data = no;
        N.link = null;

        if (head == null) {
            head = N;
        } else {
            Node temp = head;
            while (temp.link != null) {
                temp = temp.link;
            }
            temp.link = N;
        }
    }

    // Display the data
    public void display() {
        if (head == null) {
            System.out.println("Linked list is empty");
        } else {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.link;
            }
            System.out.println();
        }
    }

    // Add at the beginning
    public void addAtBegining(int no) {
        Node N = new Node();
        N.data = no;
        N.link = head;
        head = N;
    }

    // Insert at position
    public void insert(int no, int l) {
        Node N = new Node();
        N.data = no;
        N.link = null;

        if (l == 1) {
            N.link = head;
            head = N;
            return;
        }

        Node temp = head;
        for (int i = 1; i < l - 1 && temp != null; i++) {
            temp = temp.link;
        }

        if (temp == null) {
            System.out.println("Position out of range.");
        } else {
            N.link = temp.link;
            temp.link = N;
        }
    }

    // Delete at position (by value)
    public void deleteAtPosition(int val) {
        Node temp = head;
        Node prev = null;

        if (head == null) {
            System.out.println("Linked list is empty");
            return;
        }

        while (temp != null) {
            if (temp.data == val) {
                if (temp == head) {
                    head = temp.link;
                } else {
                    prev.link = temp.link;
                }
                System.out.println("Deleted " + val);
                return;
            } else {
                prev = temp;
                temp = temp.link;
            }
        }

        System.out.println("Element " + val + " not found");
    }
}

// Main class
public class LinearLinkedList {
    public static void main(String[] args) {
        LinkedList LL = new LinkedList();
        Scanner sc = new Scanner(System.in);
        int choice, num, C, loc;

        do {
            System.out.println("\n--- Linked List Menu ---");
            System.out.println("1 to Append");
            System.out.println("2 to Add at Beginning");
            System.out.println("3 to Insert at Position");
            System.out.println("4 to Delete by Value");
            System.out.println("5 to Display");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 : {
                    System.out.print("Enter number to append: ");
                    num = sc.nextInt();
                    LL.append(num);
                    break;
                }
                case 2 :{
                    System.out.print("Enter number to add at the beginning: ");
                    num = sc.nextInt();
                    LL.addAtBegining(num);
                    break;
                }
                case 3 :{
                    System.out.print("Enter number: ");
                    num = sc.nextInt();
                    System.out.print("Enter the position: ");
                    loc = sc.nextInt();
                    LL.insert(num, loc);
                    break;
                }
                case 4 :{
                    System.out.print("Enter the number to be deleted: ");
                    num = sc.nextInt();
                    LL.deleteAtPosition(num);
                    break;
                }
                case 5 : LL.display();
                default : System.out.println("Invalid choice");
            }

            System.out.println("Press 1 to continue and 0 to stop:");
            C = sc.nextInt();
        } while (C != 0);
        sc.close();
    }
}