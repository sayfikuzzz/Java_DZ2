import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Введите вещественное число (n>0): ");
        if (!scan.hasNextDouble()) {
            System.out.println("Вы должны ввести вещественное число!");
            return;
        }
        double n = scan.nextDouble();
        if (n <= 0) {
            System.out.println("Число должно быть больше 0!");
            return;
        }

        double result = func(n);                       // вызываем метод
        System.out.println("Метод вернул: " + result);
    }

    public static double func(double x) {
        long cel = (long) x;
        double drob = x - cel;
        System.out.println("Число: " + x);
        System.out.println("Целая часть: " + cel);
        System.out.println("Дробная часть: " + drob);
        return drob;                                   // возвращаем дробную часть
    }
}