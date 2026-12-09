package PROJECT.jobsheet14;
import java.util.Scanner;

public class tugas1_27 {
    static int rekursif(int n) {
        if (n == 0) {
            return 0;
        } else {
            return (2 * n - 1) + rekursif(n - 1);
        }
    }
    static int iteratif(int n) {
        int total = 0;

        for (int i = 1; i <= n; i++) {
            total = total + (2 * i - 1);
        }

        return total;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = input.nextInt();

        if (n < 0) {
            System.out.println("N tidak boleh negatif!");
        } else {
            System.out.println("\nRekursif:");
            for (int i = 1; i <= n; i++) {
                System.out.print(2 * i - 1);

                if (i < n) {
                    System.out.print(" + ");
                }
            }
            System.out.println(" = " + rekursif(n));

            System.out.println("\nIteratif:");
            for (int i = 1; i <= n; i++) {
                System.out.print(2 * i - 1);

                if (i < n) {
                    System.out.print(" + ");
                }
            }
            System.out.println(" = " + iteratif(n));

        }

        input.close();
    }
}
