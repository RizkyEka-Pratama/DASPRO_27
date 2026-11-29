package PROJECT.Jobsheet12;
import java.util.Scanner;
public class bankSampah27 {
    public static double[] inputSetoran(int n){
        Scanner input = new Scanner(System.in);
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Masukkan berat setoran nasabah ke-" + (i+1) + " (kg): ");
            setoran[i] = input.nextDouble();
        }
        input.close();
        return setoran;
    }
    public static void tampilSetoran(double[] setoran){
        System.out.println("=== DATA SETORAN NASABAH ===");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (1+i) + " : " +setoran[i] + " kg");
        }
    }
    public static  double totalSetoran(double[] setoran){
        double total = 0;

        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }
    public static double hitungSaldo(double berat, double hargaPerKg){
        return berat * hargaPerKg;
    }
    public static int nasabahTerbanyak(double[] setoran){
        int indeksTerbesar = 0;
        for (int i = 0; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksTerbesar]) {
                indeksTerbesar = i;
            }
        }
        return indeksTerbesar;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double hargaPerKg = 3000;

        System.out.println("========================");
        System.out.println("        PROGRAM SAMPAH");
        System.out.println("========================");

        System.out.println("Masukkan jumlah nasabah: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0!!!");
            input.close();
            return;
        }
        double[] setoran = inputSetoran(n);
        tampilSetoran(setoran);
        double total = totalSetoran(setoran);
        System.out.println("=== SALDO NASABAH ===");
        for (int i = 0; i < n; i++) {
            double saldo = hitungSaldo(setoran[i], hargaPerKg);

            System.out.println("Nasabah ke-" + (1+i) + " : Rp" + saldo);
    }
    int terbesar = nasabahTerbanyak(setoran);
    System.out.println("=== HASIL AKHIR ===");
    System.out.println("Total seluruh setoran : " + total + " kg");
    System.out.println("Harga per kg          : Rp" + hargaPerKg);
    System.out.println("Total saldo           : Rp" + hitungSaldo(total, hargaPerKg));
    System.out.println("Nasabah setoran terbanyak: Nasabah ke- " + (terbesar + 1));
    System.out.println("Berat setoran terbesar: " + setoran[terbesar] + " kg");
    input.close();
}
}