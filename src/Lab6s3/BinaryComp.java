package Lab6s3;

public class BinaryComp {
    static double funCalc(double x) {
        return x * x - x + Math.sqrt(x);
    }
    public static void main(double a) {
        double low = 0.0;
        double high = Math.sqrt(a) + 2.0;

        while (high - low > 1e-7) {
            double mid = (low + high) / 2.0;
            if (funCalc(mid) < a) {
                low = mid;      // корень правее
            } else {
                high = mid;      // корень левее или равен mid
            }
        }

        double x = (low + high) / 2.0;
        System.out.printf("%.6f%n", x);
    }
}
