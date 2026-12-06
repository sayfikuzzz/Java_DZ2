import java.util.DoubleSummaryStatistics;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Введите целое число N: ");
        if (!scan.hasNextInt()) {
            System.out.println("N должно быть целым числом");
            return;
        }
        int n = scan.nextInt();
        if (n <= 0){
            System.out.println("N должно быть больше 0");
            return;
        }
        boolean has = false;
        while (n > 0) {
            int digit = n % 10; // Берем последнюю цифру
            if (digit % 2 != 0){ // Проверяем на нечетность цифру
                has = true;
                break;
            }
            n /= 10;  // Отрезаем последнюю цифру
        }
        if (has)
            System.out.println("True");
        else
            System.out.println("False");

    }
}
