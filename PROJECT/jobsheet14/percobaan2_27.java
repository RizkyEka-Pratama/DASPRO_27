package PROJECT.jobsheet14;

import java.util.Scanner;

public class percobaan2_27 {
    static int hitungPangkat (int x, int y){
        if (y==0) {
            System.out.print("1");
            return 1;
        }else{
            System.out.print(x + "x");
            return (x* hitungPangkat(x, y-1));
        }
    }

    static int hitungPangkatIteratif(int x, int y){
        int total=1;
        for (int i = 0; i < y; i++) {
            total = total * x;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukan bilangan yang dihitung: ");
        int bilangan = sc.nextInt();
        System.out.print("Masukkan pangkat: ");
        int pangkat = sc.nextInt();
        System.out.println("Rekursif");
        int hasil = hitungPangkat(bilangan, pangkat);
        System.out.println(" = " + hasil);
        System.out.println("Iteratif");
        System.out.println(hitungPangkatIteratif(bilangan, pangkat));
        sc.close();
    }
    
}
