import java.util.Scanner;

public class calculator {
    /**
     * @param args
     */
    public static void main(String[] args) {
        try (Scanner reader = new Scanner(System.in)) {
            double num1, num2, result;
            char op;

            System.out.print("Enter two numbers: ");
            num1 = reader.nextDouble();
            num2 = reader.nextDouble();

            System.out.print("Enter an operator (+, -, *, /): ");
            op = reader.next().charAt(0);

            switch (op) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if (num2 != 0) result = num1 / num2;
                    else { System.out.println("Error! Division by zero."); return; }
                    break;
                default: System.out.println("Invalid operator!"); return;
            }
            System.out.println("Result: " + result);
        }
    }
}

