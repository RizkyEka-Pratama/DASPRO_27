package PROJECT.Jobsheet13;

import java.util.Scanner;

public class internet27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji=new double[5];
        int jumlahGagal=0;
        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i+1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rataRata);

        int[] hasilUjiInt = new int[hasilUji.length];
        for (int i = 0; i < hasilUji.length; i++) {
            hasilUjiInt[i] = (int) hasilUji[i];
        }

        System.out.println("uji gagal = " + jumlahGagal);
        System.out.print("rata-rata uji berhasil = (");
        for (int i = 0; i < hasilUji.length; i++) {
            if (!(hasilUjiInt[i]>=20)) {
                continue;
            }
            System.out.print(hasilUjiInt[i] + "+"); 

        }
        System.out.print(")/3 = " + rataRata);
        System.out.println("\nstatus = " + status);
        sc.close();
    }

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total/jumlahBerhasil;
    }

    public static String tentukanStatus (double rataRata) {
        String hasil;
        if (rataRata >=20) {
            hasil = "LAYAK";
        }else {
            hasil = "TIDAK LAYAK";
        }
        return hasil;
    }
}
