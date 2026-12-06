import java.sql.SQLOutput;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Введите вещественное число X: ");
        if (!scan.hasNextDouble()) {
            System.out.println("Ошибка: X должно быть числом.");
            return;
        }
        double x = scan.nextDouble();

        System.out.print("Введите целое число N (> 0): ");
        if (!scan.hasNextInt()) {
            System.out.println("Ошибка: N должно быть целым числом");
            return;
        }
        int n = scan.nextInt();
        double sum = 0;
        for (int k = 0; k <= n; k++) {
            double factorial = 1;
            for (int j = 1; j <= 2 * k; j++) {      // считаем (2k)!
                factorial *= j;
            }
            sum += Math.pow(-1, k) * Math.pow(x, 2 * k) / factorial;
        }

        System.out.println("Значение выражения: " + sum);
        System.out.println("Для сравнения Math.cos(X): " + Math.cos(x));
    }
}