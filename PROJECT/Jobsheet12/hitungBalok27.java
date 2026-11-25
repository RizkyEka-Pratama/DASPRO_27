package PROJECT.Jobsheet12;

import java.util.Scanner;

public class hitungBalok27 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p=0,l=0,t=0,L=0;
        
        
        
        // L = p * l;
        // System.out.println("Luas persegi panjang adalah " + L);
        // vol = p*l*t;
        // System.out.println("Volume balok adalah " + vol);

        for (int i = 1; i <= 3; i++) {
            System.out.println("Balok ke-" + i + ":");
            System.out.print("Masukkan panjang: ");
        p = input.nextInt();
        System.out.print("Masukkan lebar: ");
        l = input.nextInt();
        System.out.print("Masukkan tinggi: ");
        t = input.nextInt();

        int lp = hitungLuasPermukaan(p,l,t);
        int vol = hitungVolume(t, l, lp);

        System.out.println("Luas Permukaan Balok ke-" + i + " : " + lp);
        System.out.println("Volume Balok ke-" + i + "         : " + vol);
        System.out.println();
        }
        input.close();
    }
    static int hitungLuas(int pjg, int lb){
        int Luas = pjg * lb;
        return Luas;
    }
    static int hitungVolume(int tinggi, int a, int b){
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    static int hitungLuasPermukaan(int p, int l, int t){
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, l) + hitungLuas(p, l));
        return luasPermukaan;
    }
}
