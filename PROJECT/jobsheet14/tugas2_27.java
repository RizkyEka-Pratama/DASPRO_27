package PROJECT.jobsheet14;

import java.util.Scanner;

public class tugas2_27 {
    static double diskon (double hargaAwal, int tahap){
        if (tahap==0) {
            return hargaAwal;
        }else{
            double hargaBaru = hargaAwal - (hargaAwal * 0.10);
            System.out.println("Harga setelah diskon tahap "+tahap+": Rp" + hargaBaru);
            return diskon(hargaBaru, tahap-1);
    }
}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Masukkan harga barang awal: ");
    double hargaAwal = sc.nextDouble();
    System.out.print("Masukkan jumlah tahapan diskon: ");
    int tahap = sc.nextInt();
    System.out.println();
    double hargaAkhir = diskon(hargaAwal, tahap);
    System.out.println("Harga akhir: Rp" + hargaAkhir);
    sc.close();
}
}