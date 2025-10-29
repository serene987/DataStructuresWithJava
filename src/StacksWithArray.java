
import java.util.Scanner;

class Stacks{
    private int stk[] = new int[5];
    int top = 0;

    void push(int num){
        if(top == 5){
            System.out.println("Stack is full");
        } else {
            stk[top] = num;
            top++;
        }
    }

    void pop(){
        if(top == 0){
            System.out.println("Stack is empty");
        } else {
            System.out.println("Popped element: " + stk[top-1]);
            top--;
        }
    }

    void display(){
        if(top == 0){
            System.out.println("Stack is empty");
        }
        else {

            for(int i = top - 1; i >= 0 ; i--){
                System.out.print("[" + stk[i] + "]" + "->");
            }
        }
    }
}


public class StacksWithArray {
    public static void main(String[] args) {
        Stacks s = new Stacks();
        Scanner sc = new Scanner(System.in);
        int choice, num, C;
        do{
            System.out.println("\n--- Stacks With Array List Menu ---");
            System.out.println("Press 1 to Push");
            System.out.println("Press 2 to Pop");
            System.out.println("Press 3 to Display");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter number to push: ");
                    num = sc.nextInt();
                    s.push(num);
                    break;

                case 2:
                    s.pop();
                    break;

                case 3:
                    System.out.println("Stack elements: ");
                    s.display();
                    break;

            }
            System.out.println();
            System.out.println("Press 1 to continue or 0 to stop: ");
            C = sc.nextInt();

        } while(C != 0);
    }
}