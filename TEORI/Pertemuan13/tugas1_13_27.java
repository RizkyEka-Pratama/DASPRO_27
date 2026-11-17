
package TEORI.Pertemuan13;

public class tugas1_13_27 {
    public static void main(String[] args) {
        int[][] penjualan = {
            {2, 8, 6, 0},    // Dieng
            {7, 3, 6, 0},    // Soehat
            {4, 6, 5, 0},    // Sengkaling
            {0, 0, 0, 0}
        };

        String[] cabang = {
            "Dieng (0)", "Soehat (1)", "Sengkaling (2)"
        };

        String[] kategori = {
            "Novel (0)", "Komik (1)", "Ensiklopedia (2)", "Total"
        };

        int total = 0;

        for (int i = 0; i < 3; i++) {
            total = 0;

            for (int j = 0; j < 3; j++) {
                total += penjualan[i][j];
            }

            penjualan[i][3] = total;
        }

        for (int i = 0; i < 3; i++) {
            total = 0;

            for (int j = 0; j < 3; j++) {
                total += penjualan[j][i];
            }

            penjualan[3][i] = total;
        }

        for (int i = 0; i < 3; i++) {
            penjualan[3][3] += penjualan[3][i];
        }

        System.out.printf("%-20s", "Cabang / Kategori");

        for (int i = 0; i < kategori.length; i++) {
            System.out.printf("%-20s", kategori[i]);
        }
        System.out.println();

        for (int i = 0; i < penjualan.length - 1; i++) {
            System.out.printf("%-20s", cabang[i]);

            for (int j = 0; j < penjualan[i].length; j++) {
                System.out.printf("%-20d", penjualan[i][j]);
            }
            System.out.println();
        }

        System.out.printf("%-20s", "Total");

        for (int i = 0; i < penjualan[penjualan.length - 1].length; i++) {
            System.out.printf("%-20d",
                penjualan[penjualan.length - 1][i]);
        }
        System.out.println();
    }
}
