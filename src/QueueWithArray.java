import java.util.Scanner;

class Queue {
    private int[]Q = new int[5];
    private int front, rear;

    public Queue() {
            front = -1;
            rear = -1;
    }

    public void push(int n) {
        if (rear == 4) {
            System.out.println("Q is full");
        } else {
            if ((front == -1) && (rear == -1)) {
                front++;
                rear++;
                Q[front] = n;
            }
            else {
                rear++;
                Q[rear] = n;
            }
        }
    }

    public void pop(){
        if ((front== -1) || (front>rear)){
            System.out.println("Queue is empty..");
            front = -1;
            rear = -1;
        }
        else{
            System.out.println("Popped out data is "+ Q[front]);
            front++;
        }
    }

    public void display(){
        int i;
        if ((front== -1) && (rear == -1))
        {
            System.out.println("Queue is empty..");
        }
        else
        {for(i = front; i<= rear; i++)
                {
                    System.out.println(Q[i]);
                }
        }
    }
}

public class QueueWithArray {
    public static void main(String[] args) {
        Queue qa = new Queue();
        Scanner sc = new Scanner(System.in);
        int choice, num,C;

        do {
            System.out.println("\n--- Queued Array List Menu ---");
            System.out.println("1 to Push");
            System.out.println("2 to Pop");
            System.out.println("3 to Display");
            System.out.println("Enter your choice");
            choice = sc.nextInt();

            switch (choice) {
                case 1 : {
                    System.out.print("Enter number to push: ");
                    num = sc.nextInt();
                    qa.push(num);
                    break;
                }
                case 2 : {
                    qa.pop();
                    break;
                }
                case 3 :
                    qa.display();
                    break;
                default : System.out.println("Invalid choice");
            }

            System.out.println("Press 1 to continue and 0 to stop:");
            C = sc.nextInt();
        } while (C != 0);
        sc.close();
    }
}
