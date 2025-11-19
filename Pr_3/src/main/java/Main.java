import java.util.Scanner;

public class Main {
    public  static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            double a = Double.parseDouble(input.nextLine());

            System.out.print("Enter second number(or 0): ");
            double b = Double.parseDouble(input.nextLine());

            System.out.print("Choose operation(+, -, *, /, ^, |, №): ");
            String operation = input.nextLine();

            double res = 0;
            try {
                switch (operation) {
                    case "+":
                        res = calculator.sum(a, b);
                        break;
                    case "-":
                        res = calculator.sub(a, b);
                        break;
                    case "*":
                        res = calculator.mul(a, b);
                        break;
                    case  "/":
                        res = calculator.div(a, b);
                        break;
                    case "^":
                        res = calculator.pow(a, b);
                        break;
                    case "№":
                        res = calculator.sqrt(a);
                        break;
                    case "|":
                        res = calculator.abs(a);
                        break;
                    default:
                        System.out.println("Invalid input");
                        return;
                }

                System.out.println("Result: " + res);

            }
            catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }
            catch (InvalidInputException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid input format");
        }
        finally {
            System.out.println("Exiting...");
            input.close();
        }


    }


}

