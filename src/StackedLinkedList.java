
import java.util.*;

// Node class

class NodeS {
    int data;
    NodeS link;
}

// Stacked Linked List class (LIFO)

class Stack {
    NodeS top,temp;

    public void push( int no){
        NodeS n = new NodeS();
        n.data=no;
        n.link=null;
        if (top==null){
            top=n;
        }
        else{
            n.link=top;
            top=n;
        }
    }
    public void pop(){
        if (top==null){
            System.out.println("Stacked link is empty..");
        }
        else{
            System.out.println("Popped out data is "+ top.data);
            top=top.link;
        }
    }

    public void display(){
        if (top==null){
            System.out.println("Stacked link is empty..");
        }
        else{
            temp = top;
            while(temp!=null){
                System.out.println(temp.data);
                temp=temp.link;
            }
        }
    }
}
class StackedLinkedList {
    public static void main(String[] args) {
        Stack st = new Stack();
        Scanner sc = new Scanner(System.in);
        int choice, num,C;

        do {
            System.out.println("\n--- Stacked Linked List Menu ---");
            System.out.println("1 to Push");
            System.out.println("2 to Pop");
            System.out.println("3 to Display");
            System.out.println("Enter your choice");
            choice = sc.nextInt();

            switch (choice) {
                case 1 : {
                    System.out.print("Enter number to push: ");
                    num = sc.nextInt();
                    st.push(num);
                    break;
                }
                case 2 : {
                    st.pop();
                    break;
                }
                case 3 : st.display();
                    break;
                default : System.out.println("Invalid choice");
            }

            System.out.println("Press 1 to continue and 0 to stop:");
            C = sc.nextInt();
        } while (C != 0);
        sc.close();
    }
}
