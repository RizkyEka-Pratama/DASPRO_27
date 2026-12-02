package PROJECT.Jobsheet13;

import java.util.Scanner;

public class nilaiMhs27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean indikatorb;
        boolean valid;
        String[] nama = new String[0];
        double[][] nilai = new double[0][8];
        int jumlahMhs =0;
        do {
            String[] namaBaru = new String[nama.length +1];
            for (int i = 0; i < nama.length; i++) {
                namaBaru[i] = nama [i];
            }
            nama = namaBaru;

            double[][] nilaiBaru = new double[nilai.length+1][8];
            for (int i = 0; i < nilai.length; i++) {
                for (int j = 0; j < nilai[i].length; j++) {
                    nilaiBaru[i][j] = nilai[i][j];
                }
            }
            nilai = nilaiBaru;

            System.out.print("Masukkan nama mahasiswa: ");
            nama[jumlahMhs] = sc.nextLine();

            
            do {
                valid=true;
            System.out.print("Masukkan nilai kuis: ");
            nilai[jumlahMhs][0]=sc.nextDouble();
            System.out.print("Masukkan nilai UTS: ");
            nilai[jumlahMhs][1]=sc.nextDouble();
            System.out.print("Masukkan nilai UAS: ");
            nilai[jumlahMhs][2]=sc.nextDouble();

            for (int i = 3; i < 8; i++) {
                System.out.print("Masukkan nilai Tugas ke-" + (i-2)+": ");
                nilai[jumlahMhs][i] = sc.nextDouble();
            }
            for (int i = 0; i < 8; i++) {
                if (nilai[jumlahMhs][i]<0 || nilai[jumlahMhs][i]>100) {
                    valid = false;
                    break;
                }
            }
            if (!valid) {
                    System.out.println("Nilai harus 0-100");
                }
            } while (!valid);
            sc.nextLine();
            jumlahMhs++;
            
            System.out.print("Tambah mahasiswa? (y/t): ");
            String indikator = sc.nextLine();
            indikatorb = true;
            if (indikator.equalsIgnoreCase("t")) {
                indikatorb = false;
            }
        } while (indikatorb);

        double[] NA = hitungNilaiAkhir(nilai, jumlahMhs);
        String[][] status = tentukanStatus(NA, jumlahMhs);

        System.out.println("Jumlah Mahasiswa: " + jumlahMhs);
        System.out.println("Jumlah yang lulus: " + status[jumlahMhs][1]);
        System.out.println("Jumlah yang tidak lulus: " + status[jumlahMhs][2]);
        sc.close();
    }

    public static double[] hitungNilaiAkhir (double[][] nilai, int jumlahMhs){
        double[] NA = new double[jumlahMhs];
        for (int i = 0; i < jumlahMhs; i++) {
            double totalTugas = 0;
            for (int j = 3; j < 8; j++) {
                totalTugas += nilai[i][j];
            }

            double rataTugas = totalTugas/5;

            NA[i] = (nilai[i][0]*0.35)+
                    (nilai[i][1]*0.15)+
                    (nilai[i][2]*0.30)+
                    (rataTugas*0.20);
        }
        return NA;
    }

    public static String[][] tentukanStatus (double[] NA, int jumlahMhs){
        String[][] status = new String[jumlahMhs+1][3];
        int jmlLulus=0, jmlTidakLulus=0;
        for (int i = 0; i < jumlahMhs; i++) {
            if (NA[i]>50) {
                status[i][0] = "LULUS";
                jmlLulus++;
            }else{
                status[i][0] = "TIDAK LULUS";
                jmlTidakLulus++;
            }
        }
        status[jumlahMhs][1] = String.valueOf(jmlLulus);
        status[jumlahMhs][2] = String.valueOf(jmlTidakLulus);
        return status;
    }
}
