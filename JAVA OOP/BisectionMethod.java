public class BisectionMethod {

    // Define the function f(x)
    public static double f(double x) {
        return x * x * x - x - 2;
    }

    public static void main(String[] args) {

        double a = 1; // lower bound
        double b = 2; // upper bound
        double tolerance = 0.0001; // accuracy
        double c;

        if (f(a) * f(b) > 0) {
            System.out.println("Invalid interval! f(a) and f(b) must have opposite signs.");
            return;
        }

        System.out.println("Iter\t a\t\t b\t\t c\t\t f(c)");

        while ((b - a) >= tolerance) {
            // Midpoint
            c = (a + b) / 2;

            System.out.printf("%d\t %.5f\t %.5f\t %.5f\t %.5f\n",
                    0, a, b, c, f(c));

            // Check if mid is root
            if (f(c) == 0.0)
                break;

            // Decide the side to repeat the step
            if (f(a) * f(c) < 0)
                b = c;
            else
                a = c;
        }

        System.out.println("\nApproximate Root: " + (a + b) / 2);
    }
}
