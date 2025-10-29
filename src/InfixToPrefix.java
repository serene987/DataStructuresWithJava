
import java.util.Scanner;

class infixpre {
    char[] in = new char[30];
    char[] out = new char[30];
    char[] STK = new char[20];
    int top, i, j;

    infixpre() {
        top = -1;
        i = 0;
        j = 0;
    }

    void push(char ch) {
        STK[++top] = ch;
    }

    char pop() {
        return STK[top--];
    }

    void display() {
        for (int k = 0; k < j; k++) {
            System.out.print(out[k]);
        }
        System.out.println();
    }

    // check if STK is empty instead of using top == -1
    boolean empty() {
        return top == -1;
    }

    boolean isOperator(char ch) {
        return (ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '$');
    }

    int precedence(char ch) {
        if (ch == '(')
            {return 7;}
        else if (ch == ')')
            {return 6;}
        else if (ch == '$')
            {return 5;}
        else if (ch == '*' || ch == '/')
            {return 4;}
        else if (ch == '+' || ch == '-')
            {return 3;}
        else return 0;
    }
}

public class InfixToPrefix {
    // Utility: reverse char array
    static void reverse(char[] arr, int n) {
        int start = 0, end = n - 1;
        while (start < end) {
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int C;
        Scanner sc = new Scanner(System.in);

        do {
            infixpre s = new infixpre();

            System.out.print("Enter an Infix expression: ");
            String expr = sc.nextLine();

            for (int idx = 0; idx < expr.length(); idx++) {
                s.in[s.i++] = expr.charAt(idx);
            }

            // reverse infix
            reverse(s.in, s.i);

            for (int idx = 0; idx < s.i; idx++) {
                if (s.in[idx] == '(') s.in[idx] = ')';
                else if (s.in[idx] == ')') s.in[idx] = '(';
            }

            // Step 4: convert reversed infix to postfix
            for (int idx = 0; idx < s.i; idx++) {
                char z = s.in[idx];

                if (Character.isLetterOrDigit(z)) {
                    s.out[s.j++] = z;
                }
                else if (z == '(') {
                    s.push(z);
                }
                else if (z == ')') {
                    while (!s.empty() && s.STK[s.top] != '(') {
                        s.out[s.j++] = s.pop();
                    }
                    if (!s.empty()) s.pop();
                }
                else if (s.isOperator(z)) {
                    while (!s.empty() && s.STK[s.top] != '(' &&
                            s.precedence(s.STK[s.top]) >= s.precedence(z)) {
                        s.out[s.j++] = s.pop();
                    }
                    s.push(z);
                }
            }

            // Step 5: pop remaining operators
            while (!s.empty()) {
                s.out[s.j++] = s.pop();
            }

            // Step 6: reverse postfix result → prefix
            reverse(s.out, s.j);

            System.out.print("Prefix expression: ");
            s.display();

            System.out.print("Press 1 to continue or 0 to exit: ");
            C = sc.nextInt();
            sc.nextLine();
        } while (C != 0);

        sc.close();
    }
}
