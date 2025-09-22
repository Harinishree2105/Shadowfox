import java.util.Scanner;
public class EnhancedCalculator {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero!");
        }
        return a / b;
    }

    public static double squareRoot(double a) {
        return Math.sqrt(a);
    }

    public static double power(double base, double exp) {
        return Math.pow(base, exp);
    }

    public static double sine(double a) {
        return Math.sin(Math.toRadians(a)); // input in degrees
    }

    public static double cosine(double a) {
        return Math.cos(Math.toRadians(a));
    }

    public static double tangent(double a) {
        return Math.tan(Math.toRadians(a));
    }

    public static double log(double a) {
        return Math.log(a);
    }

    // --- Unit Conversions ---
    public static double celsiusToFahrenheit(double c) {
        return (c * 9 / 5) + 32;
    }

    public static double fahrenheitToCelsius(double f) {
        return (f - 32) * 5 / 9;
    }

    public static double rupeeToDollar(double r) {
        return r / 83.0; 
    }

    public static double dollarToRupee(double d) {
        return d * 83.0;
    }

 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Enhanced Calculator ===");
            System.out.println("1. Arithmetic Operations");
            System.out.println("2. Scientific Functions");
            System.out.println("3. Unit Conversion");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter first number: ");
                        double a = sc.nextDouble();
                        System.out.print("Enter second number: ");
                        double b = sc.nextDouble();
                        System.out.println("Choose + - * / %: ");
                        char op = sc.next().charAt(0);

                        switch (op) {
                            case '+': System.out.println("Result: " + add(a, b)); break;
                            case '-': System.out.println("Result: " + subtract(a, b)); break;
                            case '*': System.out.println("Result: " + multiply(a, b)); break;
                            case '/': System.out.println("Result: " + divide(a, b)); break;
                            case '%': System.out.println("Result: " + (a % b)); break;
                            default: System.out.println("Invalid operation!");
                        }
                        break;

                    case 2: 
                        System.out.println("1. sqrt  2. pow  3. sin  4. cos  5. tan  6. log");
                        int sciChoice = sc.nextInt();

                        if (sciChoice == 1) {
                            System.out.print("Enter number: ");
                            System.out.println("Result: " + squareRoot(sc.nextDouble()));
                        } else if (sciChoice == 2) {
                            System.out.print("Enter base: ");
                            double base = sc.nextDouble();
                            System.out.print("Enter exponent: ");
                            double exp = sc.nextDouble();
                            System.out.println("Result: " + power(base, exp));
                        } else {
                            System.out.print("Enter number: ");
                            double num = sc.nextDouble();
                            switch (sciChoice) {
                                case 3: System.out.println("Result: " + sine(num)); break;
                                case 4: System.out.println("Result: " + cosine(num)); break;
                                case 5: System.out.println("Result: " + tangent(num)); break;
                                case 6: System.out.println("Result: " + log(num)); break;
                                default: System.out.println("Invalid choice!");
                            }
                        }
                        break;

                    case 3: 
                        System.out.println("1. Celsius → Fahrenheit");
                        System.out.println("2. Fahrenheit → Celsius");
                        System.out.println("3. Rupee → Dollar");
                        System.out.println("4. Dollar → Rupee");
                        int convChoice = sc.nextInt();

                        System.out.print("Enter value: ");
                        double val = sc.nextDouble();

                        switch (convChoice) {
                            case 1: System.out.println("Result: " + celsiusToFahrenheit(val)); break;
                            case 2: System.out.println("Result: " + fahrenheitToCelsius(val)); break;
                            case 3: System.out.println("Result: " + rupeeToDollar(val)); break;
                            case 4: System.out.println("Result: " + dollarToRupee(val)); break;
                            default: System.out.println("Invalid choice!");
                        }
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine(); 
            }
        }
    }
}
