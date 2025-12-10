import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть a: ");
        double a = scanner.nextDouble();

        System.out.print("Введіть b: ");
        double b = scanner.nextDouble();

        System.out.print("Введіть x: ");
        double x = scanner.nextDouble();

        double f;

        if (x >= 0 && x < 7) {
            f = Math.sin(x);
        } 
        else if (x == 7) {
            f = 3 * Math.exp(a * x + 1) - 1;
        } 
        else if (x > 7 && x <= 11) {
            f = 1 / (b * x - a);
        } 
        else {
            System.out.println("x не входить у жоден з інтервалів [0,7), 7, (7,11]");
            return;
        }

        System.out.println("f(x) = " + f);
    }
}
