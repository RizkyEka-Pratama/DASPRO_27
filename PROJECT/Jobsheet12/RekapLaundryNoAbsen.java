package PROJECT.Jobsheet12;
import java.util.Scanner;

public class RekapLaundryNoAbsen {

    static Scanner input = new Scanner(System.in);

    // Array untuk menyimpan nama layanan dan harga
    static String[] namaLayanan;
    static int[] harga;
    
    // Fungsi input data berat cucian
    public static int[][] inputData(int jumlahLayanan, int jumlahHari) {

        int[][] data = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println("\nLayanan: " + namaLayanan[i]);

            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Berat cucian hari ke-" + (j + 1) + ": ");
                data[i][j] = input.nextInt();
            }
        }

        return data;
    }

    // Fungsi menampilkan seluruh data dalam bentuk tabel
    public static void tampilData(int[][] data, int jumlahHari) {

        System.out.println("\n================ REKAP DATA LAUNDRY ================");

        System.out.printf("%-20s %-12s", "Layanan", "Harga/Kg");

        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-10s", "Hari-" + (j + 1));
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {

            System.out.printf("%-20s Rp%-10d", namaLayanan[i], harga[i]);

            for (int j = 0; j < jumlahHari; j++) {
                System.out.printf("%-10d", data[i][j]);
            }

            System.out.println();
        }
    }

    // Fungsi menghitung total berat setiap layanan
    public static int totalPerLayanan(int[][] data, int idxLayanan) {

        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    // Fungsi mencari layanan dengan total cucian tertinggi
    public static void layananTerbanyak(int[][] data) {

        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {

            if (totalPerLayanan(data, i) >
                totalPerLayanan(data, indeksTerbesar)) {

                indeksTerbesar = i;
            }
        }

        System.out.println("\n=== LAYANAN TERBANYAK ===");
        System.out.println("Nama layanan : " + namaLayanan[indeksTerbesar]);
        System.out.println("Total berat  : " +
                totalPerLayanan(data, indeksTerbesar) + " kg");
    }

    // Fungsi mencari hari dengan total cucian terbesar
    public static int hariTersibuk(int[][] data) {

        int indeksHari = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {

            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeksHari = j;
            }
        }

        return indeksHari;
    }

    // Fungsi menghitung pendapatan setiap layanan
    public static void hitungPendapatan(int[][] data) {

        int totalPendapatan = 0;

        System.out.println("\n=== PENDAPATAN LAUNDRY ===");

        for (int i = 0; i < data.length; i++) {

            int totalBerat = totalPerLayanan(data, i);

            int pendapatan = totalBerat * harga[i];

            totalPendapatan += pendapatan;

            System.out.println("\nLayanan       : " + namaLayanan[i]);
            System.out.println("Total berat   : " + totalBerat + " kg");
            System.out.println("Harga per kg  : Rp" + harga[i]);
            System.out.println("Pendapatan    : Rp" + pendapatan);
        }

        System.out.println("\nTotal pendapatan seluruh layanan: Rp"
                + totalPendapatan);
    }

    // Fungsi utama
    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("       PROGRAM REKAP LAUNDRY");
        System.out.println("==================================");

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = input.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = input.nextInt();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0!");
            input.close();
            return;
        }

        namaLayanan = new String[jumlahLayanan];
        harga = new int[jumlahLayanan];

        input.nextLine();

        // Input nama layanan dan harga
        for (int i = 0; i < jumlahLayanan; i++) {

            System.out.println("\nLayanan ke-" + (i + 1));

            System.out.print("Nama layanan: ");
            namaLayanan[i] = input.nextLine();

            System.out.print("Harga per kg: Rp");
            harga[i] = input.nextInt();

            input.nextLine();
        }

        // Memanggil fungsi input data
        int[][] data = inputData(jumlahLayanan, jumlahHari);

        // Menampilkan seluruh data
        tampilData(data, jumlahHari);

        // Menampilkan total berat setiap layanan
        System.out.println("\n=== TOTAL BERAT PER LAYANAN ===");

        for (int i = 0; i < jumlahLayanan; i++) {

            System.out.println(namaLayanan[i] + " : "
                    + totalPerLayanan(data, i) + " kg");
        }

        // Mencari layanan dengan berat tertinggi
        layananTerbanyak(data);

        // Mencari hari tersibuk
        int hari = hariTersibuk(data);

        System.out.println("\n=== HARI TERSIBUK ===");
        System.out.println("Hari ke-" + (hari + 1));

        // Menghitung pendapatan
        hitungPendapatan(data);

        input.close();
    }
}
