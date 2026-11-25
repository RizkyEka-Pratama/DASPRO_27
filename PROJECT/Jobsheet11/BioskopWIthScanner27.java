package PROJECT.Jobsheet11;
import java.util.Scanner;
public class BioskopWIthScanner27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];
        System.out.println("===== MENU BIOSKOP =====");
        System.out.println("1. Input data penonton");
        System.out.println("2. Tampilkan daftar penonton");
        System.out.println("3. Exit");
        
        
        do {
        System.out.print("Pilih menu: ");
        menu = sc.nextInt();
        sc.nextLine();

            switch (menu) {
            case 1:

            while (true) {
        System.out.print("Masukkan nama: ");
        nama = sc.nextLine();
        
        while (true) {
            System.out.print("Masukkan baris: ");
            baris = sc.nextInt();

            System.out.print("Masukkan kolom: ");
            kolom = sc.nextInt();
            sc.nextLine();

            if (baris < 1 || baris > penonton.length) {
                System.out.println("Baris tidak tersedia! Input kembali.");
                continue;
            }

            if (kolom < 1 || kolom > penonton[baris - 1].length) {
                System.out.println("Kolom tidak tersedia! Input kembali.");
                continue;
            }

            if (penonton[baris - 1][kolom - 1] != null) {
                System.out.println("Kursi sudah terisi! Pilih kursi lain.");
                continue;
            }

            penonton[baris - 1][kolom - 1] = nama;

            System.out.println("Pemesanan berhasil!");
            break;
        }

        System.out.print("Input penonton lainnya? (y/n): ");
        pilihan = sc.nextLine();

        if (pilihan.equalsIgnoreCase("n")) {
        break;
}
}
                break;
            case 2:
                System.out.println("===== DAFTAR PENONTON =====");

    for (int i = 0; i < penonton.length; i++) {
        for (int j = 0; j < penonton[i].length; j++) {

            if (penonton[i][j] == null) {
                System.out.print("***\t");
            } else {
                System.out.print(penonton[i][j] + "\t");
            }
        }
        System.out.println();
    }
                break;
            default:
                break;
        }
        } while (menu!=3);

        
sc.close();
    }
}
