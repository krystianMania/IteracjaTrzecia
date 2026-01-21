package zadania.obiektowosc;

public class Calculator {
    protected void addition(double summand1, double summand2) {
        System.out.println("Sum: " + (summand1 + summand2));
    }

    protected void subtraction(double minuend, double subtrahend) {
        System.out.println("Difference: " + (minuend - subtrahend));
    }

    protected void multiplication(double factor1, double factor2) {
        System.out.println("Product: " + factor1 * factor2);
    }

    protected void division(double dividend, double divisor) {
        if (divisor != 0) {
            System.out.println("Quotient: " + (dividend / divisor));
        } else {
            System.out.println("U can not divise by 0");
        }
    }
}
