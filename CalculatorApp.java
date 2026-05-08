// Main program for lab 6.1 that demonstrates exceptions in Java
public class CalculatorApp {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("Simple Calculator Demo");
        System.out.println("Add: 5 + 3 = " + calculator.add(5, 3));
        System.out.println("Subtract: 5 - 3 = " + calculator.subtract(5, 3));
        System.out.println("Multiply: 5 * 3 = " + calculator.multiply(5, 3));

        try {
            System.out.println("Divide: 10 / 2 = " + calculator.divide(10, 2));
            System.out.println("Divide: 10 / 0 = " + calculator.divide(10, 0));
        } catch (CalculationException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("The program continues after exception handling.");
    }
}
