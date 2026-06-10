import java.util.Scanner;

public class InputReader {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();
        
        Calculator calculator = new Calculator();
        
        System.out.print("Select the operator: ");
        String operator = scanner.next();
        
        int result = 0;
        switch (operator) {
            case "+":
                result = calculator.add(num1, num2);
                break;
            case "-":
                result = calculator.sub(num1, num2);
                break;
            case "*":
                result = calculator.mul(num1, num2);
                break;
            case "/":
                result = calculator.div(num1, num2);
                break;
            default:
                System.out.println("Invalid operator!");
                scanner.close();
                return;
        }
        
        System.out.println("Result: " + result);
        
        scanner.close();
    }
}