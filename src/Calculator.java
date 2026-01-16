public class Calculator {

    public double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Error: Division by zero not possible.");
            return 0;
        }
        return (double) a / b;
    }

    public double convertToNumber(String text) {
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            System.out.println("Error: '" + text + "' is not a valid number");
            return 0;
        }
    }

    public void calculate(String operation, int a, int b) {
        switch (operation) {
            case "+": System.out.println("Result: " + (a + b)); break;
            case "-": System.out.println("Result: " + (a - b)); break;
            case "*": System.out.println("Result: " + (a * b)); break;
            case "/": System.out.println("Result: " + divide(a, b)); break;
            default: System.out.println("Error: Operation '" + operation + "' not supported");
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.divide(10, 0);
        calc.convertToNumber("abc");
        calc.calculate("&", 5, 5);
    }
}