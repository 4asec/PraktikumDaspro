package Pertemuan13;
import java.util.Scanner;

public class Survei15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] hasilSurvei = new int[10][6];
        double totalKeseluruhan = 0;

        System.out.println("=== INPUT HASIL SURVEI (Skala 1-5) ===");
        for (int i = 0; i < hasilSurvei.length; i++) {
            System.out.println("Responden ke-" + (i + 1) + ":");
            for (int j = 0; j < hasilSurvei[i].length; j++) {
                int nilai;
                do {
                    System.out.print("  Pertanyaan " + (j + 1) + ": ");
                    nilai = sc.nextInt();
                    if (nilai < 1 || nilai > 5) {
                        System.out.println("  Input harus antara 1 sampai 5!");
                    }
                } while (nilai < 1 || nilai > 5);

                hasilSurvei[i][j] = nilai;
                totalKeseluruhan += nilai;
            }
        }

        System.out.println("\n=== RATA-RATA SETIAP RESPONDEN ===");
        for (int i = 0; i < hasilSurvei.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < hasilSurvei[i].length; j++) {
                totalResponden += hasilSurvei[i][j];
            }
            System.out.printf("Responden ke-%d : %.2f\n", (i + 1), (totalResponden / hasilSurvei[i].length));
        }

        System.out.println("\n=== RATA-RATA SETIAP PERTANYAAN ===");
        for (int j = 0; j < hasilSurvei[0].length; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < hasilSurvei.length; i++) {
                totalPertanyaan += hasilSurvei[i][j];
            }
            System.out.printf("Pertanyaan ke-%d : %.2f\n", (j + 1), (totalPertanyaan / hasilSurvei.length));
        }

        int totalElemen = hasilSurvei.length * hasilSurvei[0].length;
        System.out.println("\n====================================");
        System.out.printf("Rata-rata Keseluruhan : %.2f\n", (totalKeseluruhan / totalElemen));
        System.out.println("====================================");
        sc.close();
    }
}