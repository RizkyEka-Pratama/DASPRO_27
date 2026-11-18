package PROJECT.Jobsheet10;
import java.util.Scanner;
public class latihan13_27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jawaban[][]= new int[10][6];
        int total =0,jumlah=0;
        double rata2=0;

        System.out.println("Jawab dalam rentang nilai 1-5!!");
        for (int i = 0; i < jawaban.length; i++) {
            for (int j = 0; j < jawaban[i].length; j++) {
                System.out.println("Responden " + (i+1));
                System.out.print("Pertanyaan " + (j+1) + ": ");
                jawaban[i][j]=sc.nextInt();
            }
        }

        for (int i = 0; i < jawaban.length; i++) {
            for (int j = 0; j < jawaban[i].length; j++) {
                total += jawaban[i][j];
                jumlah++;
            }
            rata2=(double)total/jumlah;
            System.out.println("Rata-rata Responden " + (i+1) + ": " + rata2);
            total=0; jumlah=0;
        }

        for (int i = 0; i < jawaban[0].length; i++) {
            for (int j = 0; j < jawaban.length; j++) {
                total += jawaban[j][i];
                jumlah++;
            }
            rata2=(double)total/jumlah;
            System.out.println("Rata-rata Pertanyaan " + (i+1) + ": " + rata2);
            total=0; jumlah=0;
        }

        for (int i = 0; i < jawaban.length; i++) {
            for (int j = 0; j < jawaban[i].length; j++) {
                total += jawaban[i][j];
                jumlah++;
            }
        }
        rata2=(double)total/jumlah;
            System.out.println("Rata-rata Secara keseluruhan: " + rata2);
            total=0; jumlah=0;

            sc.close();
    }
}
