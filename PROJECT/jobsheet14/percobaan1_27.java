package PROJECT.jobsheet14;

import java.util.Scanner;

public class percobaan1_27 {
    static int faktorialRekursif (int n) {
        if (n==0) {
            return 1;
        }else{
            return (n * faktorialRekursif(n-1));
        }
    }

    static int faktorialIteratif (int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("masukan input: ");
        int n = sc.nextInt();
        System.out.println("Iteratif: "+faktorialIteratif(n));
        System.out.println("Rekursif: "+faktorialRekursif(n));
        sc.close();
    }
}
