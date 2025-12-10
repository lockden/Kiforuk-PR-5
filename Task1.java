public class Task1 {
    public static void main(String[] args) {

        double a = 0.1;
        double b = 88;
        double c = 2e-7;

        double k = 14;

        double x = Math.pow(a, 2) * Math.exp(-Math.pow(a / b, 2));

        double y = Math.atan(Math.sqrt((a * a * c) / (4 * k)));

        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}
