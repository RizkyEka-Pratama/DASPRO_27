package PROJECT.Jobsheet12;
import java.util.Scanner;
public class tabungKerucut27 {
    static double luasLingkaran (double r){
        return 3.14 * r * r;
    }
    static double volumeTabung (double r, double t){
        return luasLingkaran(r) * t;
    }
    static double luasPermukaanTabung (double r, double t){
        return 2 * 3.14 * r * (r+t);
    }
    static double volumeKerucut (double r, double t){
        return volumeTabung(r,t)/3;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean berhenti = true;
        do {
            System.out.println("Perhitungan: ");
            System.out.println("1.Luas Lingkaran");
            System.out.println("2.Volume Tabung");
            System.out.println("3.Luas Permukaan Tabung");
            System.out.println("4.Volume Kerucut");
            System.out.println("0.exit");
            System.out.print("Pilih: ");
            int pilih = sc.nextInt();
            switch (pilih) {
            case 1:
                System.out.print("Masukkan jari-jarinya: ");
                double r = sc.nextDouble();
                double luas = luasLingkaran(r);
                System.out.println("Luas Lingkaran: " + luas);
                break;
            case 2:
                System.out.print("Masukkan jari-jarinya:");
                r = sc.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double t = sc.nextDouble();
                double vol = volumeTabung(r,t);
                System.out.println("Volume Tabung: "+vol);
                break;
            case 3:
                System.out.print("Masukkan jari-jarinya:");
                r = sc.nextDouble();
                System.out.print("Masukkan tinggi: ");
                t = sc.nextDouble();
                double lp = luasPermukaanTabung(r,t);
                System.out.println("Luas Permukaan Tabung: " + lp);
                break;
            case 4:
                System.out.print("Masukkan jari-jarinya:");
                r = sc.nextDouble();
                System.out.print("Masukkan tinggi: ");
                t = sc.nextDouble();
                double volKerucut = volumeKerucut(r,t);
                System.out.println("Volume Kerucut: " + volKerucut);
                break;
            case 0:
                berhenti=false;
                break;
            default:
                break;
        }
        } while (berhenti);
        
        sc.close();
    }
}
