package PROJECT.Jobsheet13;

import java.util.Scanner;

public class pegawai_27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahPegawai, jumlahHari = 5;
        System.out.print("Masukkan jumlah pegawai: ");
        jumlahPegawai = sc.nextInt();
        sc.nextLine();
        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][jumlahHari];
        int total[] = new int[jumlahPegawai];

        for (int i = 0; i < jamKerja.length; i++) {
            System.out.print("Masukkan nama pegawai ke-" + (i+1) + ": ");
            nama[i] = sc.nextLine();
            for (int j = 0; j < jamKerja[i].length; j++) {
                do {
                    System.out.print("Masukkan jam kerja hari ke-" + (j+1) + " (0-12): ");
                    jamKerja[i][j] = sc.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
                total[i] += jamKerja[i][j];
            }
            sc.nextLine();
        }

        int[] terbanyak = new int[jumlahPegawai];
        for (int i = 0; i < jumlahPegawai; i++) {
            terbanyak[i] = cariJamTerbanyak(jamKerja[i]);
        }

        String[] status = new String[jumlahPegawai];

        for (int i = 0; i < jumlahPegawai; i++) {
            status[i] = tentukanStatusLembur(total[i]);
        }

        int[] totalPerHari = totalPerKolom(jamKerja, jumlahHari);
        int hariTertinggi = totalPerHari[0];
        int hariTertinggiPada=1;

        for (int i = 0; i < totalPerHari.length; i++) {
            if (totalPerHari[i] > hariTertinggi) {
                hariTertinggi = totalPerHari[i];
                hariTertinggiPada=i+1;
            }
        }

        for (int i = 0; i < jamKerja.length; i++) {
            System.out.println("Nama Pegawai: " + nama[i]);
                System.out.println("total: " + total[i]);
                System.out.println("terbanyak: " + terbanyak[i]);
                System.out.println("status: " + status[i]);
        }
        System.out.print("Total per kolom (hari 1-5): ");
        for (int i : totalPerHari) {
            System.out.print(i + ", ");
        }
        System.out.println("hari tertinggi adalah hari " + hariTertinggiPada);
        sc.close();
    }
    public static int cariJamTerbanyak(int[] jamKerja){
        int terbanyak = 0;
        for (int i = 0; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbanyak) {
                terbanyak = jamKerja[i];
            }
        }
        return terbanyak;
    }
    public static String tentukanStatusLembur(int total){
        if (total> 40) {
            return "LEMBUR";
        }else{
            return "TIDAK LEMBUR";
        }
    }
    public static int[] totalPerKolom(int[][] jamKerja, int jumlahHari){
        int[] totalPerHari = new int[jumlahHari];
        for (int j = 0; j < jumlahHari; j++) {
            for (int i = 0; i < jamKerja.length; i++) {
                totalPerHari[j] += jamKerja[i][j];
            }
        }
        return totalPerHari;
    }
}

