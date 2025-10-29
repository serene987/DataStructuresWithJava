import java.util.Scanner;

class infixpost {
    char[] in = new char[30];
    char[] out = new char[30];
    char[] STK = new char[20];
    int top, i, j;

    infixpost() {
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
    // check if STK is empty instead of using top == -1 everywhere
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
        else return 2;
    }
}

public class InfixToPostfix {
    public static void main(String[] args) {
        int C;
        Scanner sc = new Scanner(System.in);

        do {
            infixpost s = new infixpost();

            System.out.print("Enter an Infix expression: ");
            String expr = sc.nextLine();

            // copy infix expression into char array
            for (int idx = 0; idx < expr.length(); idx++) {
                s.in[s.i++] = expr.charAt(idx);
            }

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
                    if (!s.empty()) s.pop(); // remove '('
                }
                else if (s.isOperator(z)) {
                    while (!s.empty() && s.STK[s.top] != '(' &&
                            s.precedence(s.STK[s.top]) >= s.precedence(z)) {
                        s.out[s.j++] = s.pop();
                    }
                    s.push(z);
                }
            }

            // pop remaining operators
            while (!s.empty()) {
                s.out[s.j++] = s.pop();
            }

            System.out.print("Postfix expression: ");
            s.display();

            System.out.print("Press 1 to continue or 0 to exit: ");
            C = sc.nextInt();
            sc.nextLine(); // consume newline
        } while (C != 0);
        sc.close();
    }
}
