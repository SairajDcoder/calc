public class Main {

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        if (args.length == 3) {
            double a = Double.parseDouble(args[0]);
            String operator = args[1];
            double b = Double.parseDouble(args[2]);

            double result = switch (operator) {
                case "+" -> calculator.add(a, b);
                case "-" -> calculator.subtract(a, b);
                case "*" -> calculator.multiply(a, b);
                case "/" -> calculator.divide(a, b);
                default -> throw new IllegalArgumentException("Unsupported operator: " + operator);
            };

            System.out.println(a + " " + operator + " " + b + " = " + result);
            return;
        }

        double a = 12;
        double b = 4;

        System.out.println("Calculator Demo (a = " + a + ", b = " + b + ")");
        System.out.println("Add:      " + calculator.add(a, b));
        System.out.println("Subtract: " + calculator.subtract(a, b));
        System.out.println("Multiply: " + calculator.multiply(a, b));
        System.out.println("Divide:   " + calculator.divide(a, b));
    }
}
