// Simple calculator class that uses object-oriented style
public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) throws CalculationException {
        if (b == 0) {
            throw new CalculationException("Cannot divide by zero");
        }
        return (double) a / b;
    }
}
