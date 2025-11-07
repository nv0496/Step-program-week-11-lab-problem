import java.util.Stack;
import java.util.Scanner;

public class PostfixEvaluation {

    // Function to evaluate postfix expression
    public static int evaluatePostfix(String expression) {
        Stack<Integer> stack = new Stack<>();
        String[] tokens = expression.split(" "); // Split by space

        for (String token : tokens) {
            // If it's a number → push to stack
            if (Character.isDigit(token.charAt(0))) {
                stack.push(Integer.parseInt(token));
            } 
            // Else it's an operator → pop 2 operands and apply
            else {
                int val2 = stack.pop();
                int val1 = stack.pop();

                switch (token) {
                    case "+":
                        stack.push(val1 + val2);
                        break;
                    case "-":
                        stack.push(val1 - val2);
                        break;
                    case "*":
                        stack.push(val1 * val2);
                        break;
                    case "/":
                        stack.push(val1 / val2);
                        break;
                }
            }
        }

        // The final result will be the only value in the stack
        return stack.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter postfix expression (space separated): ");
        String expression = sc.nextLine();

        int result = evaluatePostfix(expression);
        System.out.println("Result: " + result);

        sc.close();
    }
}
