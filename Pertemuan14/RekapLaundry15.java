package Pertemuan14;
import java.util.Scanner;

public class RekapLaundry15 {
    static void inputBerat(Scanner sc, int[][] data, String[] layanan) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("Input berat cucian layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaKg) {
        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-16s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf(" %-10s", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-16s Rp%-8d", layanan[i], hargaKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf(" %-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxTotal = totalPerLayanan(data, 0);
        for (int i = 1; i < data.length; i++) {
            int t = totalPerLayanan(data, i);
            if (t > maxTotal) {
                maxTotal = t;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan berat tertinggi: " + layanan[idxMax] + " (" + maxTotal + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;
        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }

        for (int j = 1; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaKg) {
        int totalPendapatan = 0;
        int jumlahHari = data[0].length;
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            int berat = totalPerLayanan(data, i);
            int pendapatan = berat * hargaKg[i];
            totalPendapatan += pendapatan;
            System.out.println(layanan[i] + " (" + berat + " kg) : Rp" + pendapatan);
        }
        System.out.println("Total pendapatan " + jumlahHari + " hari : Rp" + totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner Raffa = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = Raffa.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = Raffa.nextInt();
        Raffa.nextLine();

        String[] layanan = new String[jmlLayanan];
        int[] hargaKg = new int[jmlLayanan];
        int[][] data = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = Raffa.nextLine();
            System.out.print("Harga per kg untuk " + layanan[i] + ": ");
            hargaKg[i] = Raffa.nextInt();
            Raffa.nextLine();
        }

        inputBerat(Raffa, data, layanan);
        tampilTabel(data, layanan, hargaKg);
        layananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxSibuk + 1));

        hitungPendapatan(data, layanan, hargaKg);
        Raffa.close();
    }
}