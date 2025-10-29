import java.util.Scanner;

// Node class

class NodeQ {
    int data;
    NodeQ link;
}

// Queue Linked List class (FIFO)

class Queues {
    NodeQ Front,temp,rear;

    public void push( int no){
        NodeQ n = new NodeQ();
        n.data=no;
        n.link=null;
        if (Front==null){
            Front=n;
            rear=n;
        }
        else{
            rear.link=n;
            rear=n;
        }
    }

    public void pop(){
        if (Front==null){
            System.out.println("Queue link is empty..");
        }
        else{
            System.out.println("Popped out data is "+ Front.data);
            Front=Front.link;
        }
    }

    public void display(){
        if (Front==null){
            System.out.println("Queue link is empty..");
        }
        else{
            temp = Front;
            while(temp!=null){
                System.out.println(temp.data);
                temp=temp.link;
            }
        }
    }
}

public class QueueLinkedList {
    public static void main(String[] args) {
        Queues Q = new Queues();
        Scanner sc = new Scanner(System.in);
        int choice, num,C;

        do {
            System.out.println("\n--- Queued Linked List Menu ---");
            System.out.println("1 to Push");
            System.out.println("2 to Pop");
            System.out.println("3 to Display");
            System.out.println("Enter your choice");
            choice = sc.nextInt();

            switch (choice) {
                case 1 : {
                    System.out.print("Enter number to push: ");
                    num = sc.nextInt();
                    Q.push(num);
                    break;
                }
                case 2 : {
                    Q.pop();
                    break;
                }
                case 3 : Q.display();
                    break;
                default : System.out.println("Invalid choice");
            }

            System.out.println("Press 1 to continue and 0 to stop:");
            C = sc.nextInt();
        } while (C != 0);
        sc.close();
    }
}
