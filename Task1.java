import java.util.Scanner;

public class Task1 {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Введите число A: ");
        if (!scan.hasNextInt()) {
            System.out.println("Ошибка: A должно быть целым числом.");
            return;
        }
        int A = scan.nextInt();
        System.out.print("Введите число B: ");
        if (!scan.hasNextInt()) {
            System.out.println("Ошибка: B должно быть целым числом.");
            return;
        }
        int B = scan.nextInt();
        if (A >= B) {
            System.out.println("Ошибка: A должно быть меньше B.");
            return;
        }
        int count = 0;
        for (int i = A; i <= B; i++){
            count += 1;
            System.out.println(i);
        }
        System.out.println("Кол-во чисел между A и B включительно: " + count);


    }
}
