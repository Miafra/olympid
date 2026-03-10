import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите сумму: ");
        int n = scanner.nextInt();
        double NDS;
        NDS = n * 0.2;
        System.out.println("НДС = " + NDS);
        double nNDS = n - NDS;
        System.out.println("Сумма с вычетом НДС = " + nNDS);


    }
}
