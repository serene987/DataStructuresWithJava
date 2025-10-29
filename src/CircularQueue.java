//import java.util.Scanner;
//
//class CircQueue {
//    int size, F, R;
//    int[] Q = new int[size];
//    Scanner sc = new Scanner(System.in);
//
//    CircQueue(int size) {
//        F = -1;
//        R = -1;
//    }
//
//    void push() {
//        System.out.println("Enter value to push:");
//        val = sc.nextInt();
//
//        if ((F == 0 ) && (R == size - 1)) {
//            System.out.println("Queue is Full");
//        } else {
//            if (F == -1) {
//                F = 0;
//                R = 0;
//            }
//            else if ((R == size - 1) && (F != 0)) {
//                R = 0;
//            }
//            else {
//                R++;
//            }
//            Q[R] = val;
//            System.out.println("Pushed: " + val);
//        }
//        System.out.println("Front is " + Q[F]);
//        System.out.println("Rear is" + Q[R]);
//    }
//
//    void pop() {
//        if (F == -1) {
//            System.out.println("Queue is Empty");
//        } else {
//            System.out.println("Popped value is: " +Q[F]);
//
//            if (F == R) {
//                F = -1;
//                R = -1;
//            }
//            else if (F == size - 1) {
//                F = 0;
//            }
//            else {
//                F++;
//            }
//        }
//    }
//
//    void display() {
//        if (F == -1) {
//            System.out.println("Queue is Empty");
//        } else {
//            int i =F;
//            while (F<R) {
//                System.out.print(Q[i]);
//                if (i == R)
//                    break;
//                if (i == size - 1)
//                    i = 0;
//                else
//                    i++;
//            }
//        }
//    }
//}
//
//public class CircularQueue {
//    public static void main(String[] args) {
//        int Q = new size;
//        Scanner sc = new Scanner(System.in);
//        String choice;
//
//        System.out.println("Enter size of CircularQ:");
//        size = sc.nextInt();
//
//        CircQueue cq = new CircQueue(size);
//
//        do {
//            System.out.println("\n--- CircularQ Menu ---");
//            System.out.println("1. Push");
//            System.out.println("2. Pop");
//            System.out.println("3. Display");
//            System.out.println("cq. Quit");
//            System.out.print("Enter your choice: ");
//            choice = sc.next();
//
//            switch (choice) {
//                case "1":
//                    cq.push();
//                    break;
//                case "2":
//                    cq.pop();
//                    break;
//                case "3":
//                    cq.display();
//                    break;
//                case "Q":
//                case "q":
//                    System.out.println("Exiting...");
//                    break;
//                default:
//                    System.out.println("Invalid choice! Try again.");
//            }
//        }while (choice != "Q");
//        sc.close();
//    }
//}
