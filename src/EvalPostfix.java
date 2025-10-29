import java.util.Scanner;

class PostfixEval{
     int STK[] = new int[20];
     int top = -1;

    void push(int z) {
        top++;
        STK[top] = z;
    }

    int pop() {
        int z = STK[top];
        top--;
        return z;
    }
}

public class EvalPostfix {
    public static void main(String [] args){
    int z,i,op1,op2,ans;
    //int ip[] = new int[20]; ????
    String choice;
    Scanner sc = new Scanner(System.in);

    do{
    PostfixEval pe = new PostfixEval();
        System.out.println("Enter Postfix Expression: (e.g, 23+5*)");
        String ip = sc.nextLine();

        for (i = 0; i < ip.length(); i++) {
            char ch = ip.charAt(i);

            switch (ch)
            {
                case '0':
                    z = 0;
                    pe.push(z);
                    break;
                case '1':
                    z = 1;
                    pe.push(z);
                    break;

                case '2':
                    z = 2;
                    pe.push(z);
                    break;

                case '3':
                    z = 3;
                    pe.push(z);
                    break;

                case '4':
                    z = 4;
                    pe.push(z);
                    break;

                case '5':
                    z = 5;
                    pe.push(z);
                    break;

                case '6':
                    z = 6;
                    pe.push(z);
                    break;

                case '7':
                    z = 7;
                    pe.push(z);
                    break;

                case '8':
                    z = 8;
                    pe.push(z);
                    break;

                case '9':
                    z = 9;
                    pe.push(z);
                    break;

                case '+':
                    op2 = pe.pop();
                    op1 = pe.pop();
                    ans = op1 + op2;
                    pe.push(ans);
                    break;

                case '*':
                    op2 = pe.pop();
                    op1 = pe.pop();
                    ans = op1 * op2;
                    pe.push(ans);
                    break;

                case '/':
                    op2 = pe.pop();
                    op1 = pe.pop();
                    ans = op1 / op2;
                    pe.push(ans);
                    break;

                case '-':
                    op2 = pe.pop();
                    op1 = pe.pop();
                    ans = op1 - op2;
                    pe.push(ans);
                    break;

                case '^':
                    op2 = pe.pop();
                    op1 = pe.pop();
                    ans = (int)Math.pow(op1, op2);
                    pe.push(ans);
                    break;

                default:
                    System.out.println("Invalid character: " + ch);
                    break;
            }
        }
        System.out.println("Result = " + pe.pop());

        System.out.print("Press Q if you want to quit: ");
        choice = sc.nextLine().trim();

    } while (!choice.equalsIgnoreCase("Q"));
        sc.close();
    }
}
