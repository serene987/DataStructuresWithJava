
import java.util.*;

// Node class

class NodeC {
    int data;
    NodeC link;
}

// Circular Linked List class

class CircularList {
    NodeC head, temp,prev;

    void append(int num) {
        NodeC n = new NodeC();
        n.data = num;
//        System.out.println("In Circular Append");
        if(head == null) {
            n.link = n;      // only when the list is empty
            head = n;
        } else {
            temp = head;
            while (temp.link != head) {
                temp = temp.link;
            }
            temp.link = n;
            n.link = head;
            // prints data backwards
            // head=n;
        }
    }
    void display() {
        if (head == null) {
            System.out.println("Circular Linked list is empty:");
        } else {
            temp = head;
            while (temp.link != head) {
                System.out.println(temp.data);
                temp = temp.link;  // FIXED: now it moves to the next NodeC
            }
                 System.out.println(temp.data);  // Print the last data in last NodeC
        }
    }

    void addAtBegining(int no){
        NodeC n = new NodeC();
        n.data=no;
        temp =head;
        while(temp.link!= head)
        {
            temp =temp.link;
        }
        temp.link =n;
        n.link=head;
        head =n;
    }

    void insert(int num, int pos) {
        NodeC n = new NodeC();
        n.data = num;

        // If inserting at position 1, same as add at beginning
        if (pos == 1) {
            temp = head;
            while (temp.link != head) {
                temp = temp.link;
            }
            temp.link = n;
            n.link = head;
            head = n;
        } else {
            temp = head;
            int i = 1;

            // Traverse to the (pos-1)th node
            while (i < pos - 1 && temp.link != head) {
                temp = temp.link;
                i++;
            }

            // Insert the new node
            n.link = temp.link;
            temp.link = n;
        }
    }

    void deleteAtPosition(int no){
        temp=head;
        prev=head;
        while(temp.link!=head)
        {
            if (no==temp.data)
            {
                if (temp==head)
                {
                    while(temp.link!=head)
                    {
                        temp=temp.link;
                    }
                    temp.link=head.link;
                    head=head.link;
                }
                else {
                    prev.link=temp.link;
                    temp=prev.link;
                }
            }
            else {
                prev=temp;
                temp=temp.link;
            }
        }
    }
}

// Main class
public class CircularLinkedList {
    public static void main(String[] args) {
        CircularList LL = new CircularList();
        Scanner sc = new Scanner(System.in);
        int choice, num, C, loc;

        do {
            System.out.println("\n--- Circular Linked List Menu ---");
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
                case 2 : {
                    System.out.print("Enter number to add at the beginning: ");
                    num = sc.nextInt();
                    LL.addAtBegining(num);
                    break;
                }
                case 3 : {
                    System.out.print("Enter number: ");
                    num = sc.nextInt();
                    System.out.print("Enter the position: ");
                    loc = sc.nextInt();
                    LL.insert(num, loc);
                    break;
                }
                case 4 : {
                    System.out.print("Enter the number to be deleted: ");
                    num = sc.nextInt();
                    LL.deleteAtPosition(num);
                    break;
                }
                case 5 : LL.display();
                break;
                default : System.out.println("Invalid choice");
            }

            System.out.println("Press 1 to continue and 0 to stop:");
            C = sc.nextInt();
        } while (C != 0);
        sc.close();
    }
}