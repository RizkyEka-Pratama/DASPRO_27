
package TEORI.Pertemuan13;

import java.util.Scanner;

public class tugas2_13_27 {
    public static void main(String[] args) {
        String[] kota = {"Tokyo", "Osaka", "Sapporo", "Fukuoka", "Naha"};
        double[][] suhu = new double[5][7];

        Scanner sc = new Scanner(System.in);

        double tertinggi = 0,terendah = 0;
        int kotaTertinggi=0,kotaTerendah=0,hariTertinggi=0,hariTerendah=0;

        for (int i = 0; i < suhu.length; i++) {
            for (int j = 0; j < suhu[i].length; j++) {
                System.out.print(kota[i] + " hari " + (j + 1) + ": ");
                suhu[i][j] = sc.nextDouble();

                if (i == 0 && j == 0) {
                    tertinggi = suhu[i][j];
                    terendah = suhu[i][j];
                }

                if (suhu[i][j] > tertinggi) {
                    tertinggi = suhu[i][j];
                    kotaTertinggi=i;
                    hariTertinggi=j;
                }

                if (suhu[i][j] < terendah) {
                    terendah = suhu[i][j];
                    kotaTerendah=i;
                    hariTerendah=j;
                }
            }
        }


System.out.println("\n========== TABEL SUHU ==========");

System.out.printf("%-12s", "Kota");

for (int j = 0; j < 7; j++) {
    System.out.printf("%8s", "Hari " + (j + 1));
}

System.out.println();

for (int i = 0; i < suhu.length; i++) {
    System.out.printf("%-12s", kota[i]);

    for (int j = 0; j < suhu[i].length; j++) {
        System.out.printf("%8.1f", suhu[i][j]);
    }

    System.out.println();
}

        System.out.println("Suhu tertinggi pada kota " + kota[kotaTertinggi] + " dan hari ke-" + (hariTertinggi+1) + " dengan nilai: " + tertinggi);
        System.out.println("Suhu terendah pada kota " + kota[kotaTerendah] + " dan hari ke-" + (hariTerendah+1) + " dengan nilai: " + terendah);

        sc.close();
    }
}
