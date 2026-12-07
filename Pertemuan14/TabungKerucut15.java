package Pertemuan14;
import java.util.Scanner;

public class TabungKerucut15 {
    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        return luasLingkaran(r) * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * luasLingkaran(r) + 2 * Math.PI * r * t;
    }

    static double volumeKerucut(double r, double t) {
        return volumeTabung(r, t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner Raffa = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n=== MENU TABUNG & KERUCUT ===");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = Raffa.nextInt();

            if (pilih == 1) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = Raffa.nextDouble();
                System.out.printf("Luas Lingkaran: %.2f\n", luasLingkaran(r));
            } else if (pilih == 2) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = Raffa.nextDouble();
                System.out.print("Masukkan tinggi (t): ");
                double t = Raffa.nextDouble();
                System.out.printf("Volume Tabung: %.2f\n", volumeTabung(r, t));
            } else if (pilih == 3) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = Raffa.nextDouble();
                System.out.print("Masukkan tinggi (t): ");
                double t = Raffa.nextDouble();
                System.out.printf("Luas Permukaan Tabung: %.2f\n", luasPermukaanTabung(r, t));
            } else if (pilih == 4) {
                System.out.print("Masukkan jari-jari (r): ");
                double r = Raffa.nextDouble();
                System.out.print("Masukkan tinggi (t): ");
                double t = Raffa.nextDouble();
                System.out.printf("Volume Kerucut: %.2f\n", volumeKerucut(r, t));
            } else if (pilih == 0) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        } while (pilih != 0);

        Raffa.close();
    }
}