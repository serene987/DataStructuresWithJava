import java.util.Scanner;

class CircularQ {
    int SIZE;               // Maximum size of the circular queue
    int front, rear;        // Front and rear pointers
    int[] queue;            // Array to store queue elements
    Scanner sc = new Scanner(System.in);

    // Constructor to initialize queue
    CircularQ(int size) {
        SIZE = size;
        queue = new int[SIZE];
        front = -1;
        rear = -1;
    }

    // Method to insert a val into the circular queue
    void push() {
        System.out.println("Enter value to push:");
        int value = sc.nextInt();

        // Full condition
        if ((front == 0 && rear == SIZE - 1) || (rear + 1 == front)) {
            System.out.println("Queue is Full");
        } else {
            // First element being inserted
            if (front == -1) {
                front = 0;
                rear = 0;
            }
            // Wrap-around condition
            else if (rear == SIZE - 1 && front != 0) {
                rear = 0;
            }
            // Normal case
            else {
                rear++;
            }
            queue[rear] = value;
            System.out.println("Pushed: " + value);
        }
    }

    // Method to delete (pop) an element from the circular queue
    void pop() {
        // Empty condition
        if (front == -1) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Popped: " + queue[front]);

            // Only one element left
            if (front == rear) {
                front = -1;
                rear = -1;
            }
            // Wrap-around case
            else if (front == SIZE - 1) {
                front = 0;
            }
            // Normal case
            else {
                front++;
            }
        }
    }

    // Method to display elements in the queue
    void display() {
        if (front == -1) {
            System.out.println("Queue is Empty");
        } else {
            System.out.print("Queue elements: ");
            int i = front;

            // Print elements from front to rear considering wrap-around
            while (true) {
                System.out.print(queue[i] + " ");
                if (i == rear)
                    break;
                if (i == SIZE - 1)
                    i = 0;     // Wrap-around
                else
                    i++;
            }
            System.out.println();
        }
    }
}

public class CircularQueueCopy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;

        System.out.println("Enter size of Circular Queue:");
        int size = sc.nextInt();

        // Create queue object
        CircularQ cq = new CircularQ(size);

        // Menu-driven program
        do {
            System.out.println("\n--- Circular Queue Menu ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Display");
            System.out.println("cq. Quit");
            System.out.print("Enter your choice: ");
            choice = sc.next();

            switch (choice) {
                case "1":
                    cq.push();
                    break;
                case "2":
                    cq.pop();
                    break;
                case "3":
                    cq.display();
                    break;
                case "Q":
                case "q":
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (!choice.equalsIgnoreCase("Q"));

        sc.close();
    }
}
