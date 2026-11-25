package PROJECT.Jobsheet12;

import java.util.Scanner;

public class kafe27 {


    public static void Menu(String namaPelanggan) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15.000");
        System.out.println("2. Cappuccino - Rp 20.000");
        System.out.println("3. Latte      - Rp 22.000");
        System.out.println("4. Tek Tarik  - Rp 12.000");
        System.out.println("5. Roti Bakar - Rp 10.000");
        System.out.println("6. Mie Goreng - Rp 18.000");
        System.out.println("=========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan");
    }

    public static int hitungTotalHarga27(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {
            15000, 20000, 22000,
            12000, 10000, 18000
        };

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;

        return hargaTotal;
    }

    public static int hitungDiskon(String kodePromo, boolean isMember) {
        int persenDiskon = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persenDiskon = 50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persenDiskon = 30;
        } else if (!kodePromo.equals("-")) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persenDiskon += 10;
        }

        return persenDiskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Menu("Andi");

        int totalSemua = 0;
        int i = 1;

        do {
            System.out.print("Masukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (!(pilihanMenu >= 1 && pilihanMenu <= 6)) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();

            int totalBayar = hitungTotalHarga27(pilihanMenu, banyakItem);

            System.out.println("Total harga untuk pesanan ke-" + i
                    + " Anda: Rp" + totalBayar);

            totalSemua += totalBayar;

            sc.nextLine();

            System.out.print("Apakah ingin menambah pesanan (y/t): ");
            String ulang = sc.nextLine();

            if (ulang.equalsIgnoreCase("t")) {

                System.out.print("Masukkan kode promo (jika tidak ada -): ");
                String kodePromo = sc.nextLine();

                System.out.print("Apakah Anda member (y/t): ");
                String member = sc.nextLine();

                boolean isMember = member.equalsIgnoreCase("y");

                int diskon = hitungDiskon(kodePromo, isMember);

                int besarDiskon = totalSemua * diskon / 100;

                int totalAkhir = totalSemua - besarDiskon;

                System.out.println("\n===== STRUK PEMBAYARAN =====");
                System.out.println("Total harga    : Rp" + totalSemua);
                System.out.println("Diskon         : " + diskon + "%");
                System.out.println("Besar diskon   : Rp" + besarDiskon);
                System.out.println("Total bayar    : Rp" + totalAkhir);
                System.out.println("============================");

                break;
            }

            i++;

        } while (true);

        sc.close();
    }
}


    // public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
    //     System.out.println("Selamat datang, " + namaPelanggan + "!");

    //     if (isMember) {
    //         System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
    //     }
    //     if (jamKunjung>=14 && jamKunjung<=16) {
    //         System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
    //     }

    //     System.out.println("===== MENU RESTO KAFE =====");
    //     System.out.println("1. Kopi Hitam - Rp 15.000");
    //     System.out.println("2. Cappuccino - Rp 20.000");
    //     System.out.println("3. Latte      - Rp 22.000");
    //     System.out.println("4. Tek Tarik  - Rp 12.000");
    //     System.out.println("5. Roti Bakar - Rp 10.000");
    //     System.out.println("6. Mie Goreng - Rp 18.000");
    //     System.out.println("=========================");
    //     System.out.println("Silahkan pilih menu yang Anda inginkan");
    // }

    // public static void main(String args[]) {
    //     Scanner sc = new Scanner(System.in);
    //     System.out.print("Masukkan nama: ");
    //     String pelanggan = sc.nextLine();
    //     System.out.print("apakah anda member(y/n): ");
    //     String member = sc.nextLine();
    //     boolean Member = false;
    //     if (member.equalsIgnoreCase("y")) {
    //         Member = true;
    //     }
    //     System.out.print("Jam berapa anda datang: ");
    //     int jamKunjung = sc.nextInt();
    //     Menu(pelanggan, Member, jamKunjung);
    // }

