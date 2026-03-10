import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первое число: ");
        int q = scanner.nextInt();

        System.out.println("Введите второе число: ");
        int w = scanner.nextInt();

        System.out.println("Введите третье число: ");
        int e = scanner.nextInt();

        int max = q;
        if (w > max) {
            max = w;
        }
        if (e > max) {
            max = e;
        }

        System.out.println("Наибольшее число : " + max);
    }
}
