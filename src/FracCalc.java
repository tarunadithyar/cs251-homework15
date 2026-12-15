import java.util.Scanner;

import edu.uwm.cs251.Rational;

/**
 * A calculator that performs arithmetic on rational numbers.
 */
public class FracCalc {

    /**
     * Read fraction expressions and print their results.
     * Each expression consists of a fraction, an operator, and another fraction.
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            while (true) {
                System.out.println("Type a fraction an operation (e.g. '+') and another fraction:");

                if (!s.hasNext()) {
                    break;
                }

                String first = s.next();
                if (!s.hasNext()) {
                    break;
                }
                String operation = s.next();
                if (!s.hasNext()) {
                    break;
                }
                String second = s.next();

                Rational left = Rational.fromString(first);
                Rational right = Rational.fromString(second);
                Rational result;

                switch (operation) {
                case "+":
                    result = left.add(right);
                    break;
                case "-":
                    result = left.add(right.neg());
                    break;
                case "*":
                    result = left.mul(right);
                    break;
                case "/":
                    result = left.mul(right.inv());
                    break;
                default:
                    throw new IllegalArgumentException("Unknown operation: " + operation);
                }

                System.out.println("result is " + result);
            }
        }
    }
}
