public class Program {
    public static void main(String[] args) {
        new Program();
    }
    public Program()
    {
        // Test 1: Simple polynomial 1 + 2x + 3x^2
        double[] coeffs1 = {1, 2, 3};
        Polynomial p1 = new Polynomial(coeffs1);

        System.out.println("Polynomial p1: " + p1);
        System.out.println("p1 evaluated at x=2: " + p1.evaluate(2));

        Polynomial p1Derivative = p1.derivative();
        System.out.println("Derivative of p1: " + p1Derivative);
        System.out.println("Derivative evaluated at x=2: " + p1Derivative.evaluate(2));

        System.out.println("\n---------------------------\n");

        // Test 2: Polynomial with negative and zero coefficients: -5 + 0x + 4x^3
        double[] coeffs2 = {-5, 0, 0, 4};
        Polynomial p2 = new Polynomial(coeffs2);

        System.out.println("Polynomial p2: " + p2);

        System.out.println("p2 evaluated at x=1: " + p2.evaluate(1));

        Polynomial p2Derivative = p2.derivative();
        System.out.println("Derivative of p2: " + p2Derivative);
        System.out.println("Derivative evaluated at x=1: " + p2Derivative.evaluate(1));

        System.out.println("\n---------------------------\n");

        // Test 3: Constant polynomial
        double[] coeffs3 = {7};
        Polynomial p3 = new Polynomial(coeffs3);

        System.out.println("Polynomial p3: " + p3);
        System.out.println("p3 evaluated at x=5: " + p3.evaluate(5));

        Polynomial p3Derivative = p3.derivative();
        System.out.println("Derivative of p3: " + p3Derivative);
        System.out.println("Derivative evaluated at x=5: " + p3Derivative.evaluate(5));

        System.out.println("\n---------------------------\n");

        // Test 4: Polynomial with coefficient 1 and -1
        double[] coeffs4 = {0, 1, -1};
        Polynomial p4 = new Polynomial(coeffs4);

        System.out.println("Polynomial p4: " + p4);
        System.out.println("p4 evaluated at x=3: " + p4.evaluate(3));

        Polynomial p4Derivative = p4.derivative();
        System.out.println("Derivative of p4: " + p4Derivative);
        System.out.println("Derivative evaluated at x=3: " + p4Derivative.evaluate(3));
    }
}
