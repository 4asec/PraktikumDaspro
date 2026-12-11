package Pertemuan15;
import java.util.Scanner;

public class Pegawai15 {
    public static int cariJamTerbanyak(int[] jamPegawai) {
        int max = jamPegawai[0];
        for (int i = 0; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > max) {
                max = jamPegawai[i];
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner Raffa = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jmlPegawai = Raffa.nextInt();
        Raffa.nextLine();

        String[] nama = new String[jmlPegawai];
        int[][] jamKerja = new int[jmlPegawai][5];
        int[] totalPerHari = new int[5];

        for (int i = 0; i < jmlPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            nama[i] = Raffa.nextLine();

            int totalPegawai = 0;
            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Jam kerja hari " + (j + 1) + " (0-12): ");
                    int jam = Raffa.nextInt();

                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        totalPegawai += jam;
                        totalPerHari[j] += jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            Raffa.nextLine();

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalPegawai);
            System.out.println("-> " + nama[i] + " | Total: " + totalPegawai + " | Terbanyak: " + jamTerbanyak + " | Status: " + status);
        }

        int hariTertinggi = 0;
        int maxHari = totalPerHari[0];
        System.out.println("\n=== TOTAL JAM KERJA PER HARI ===");
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari[j] + " jam");
            if (totalPerHari[j] > maxHari) {
                maxHari = totalPerHari[j];
                hariTertinggi = j;
            }
        }

        System.out.println("Hari dengan total jam tertinggi: Hari " + (hariTertinggi + 1));
        Raffa.close();
    }
}