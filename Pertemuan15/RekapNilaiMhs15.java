package Pertemuan15;

import java.util.Scanner;

public class RekapNilaiMhs15 {

    public static double hitungNa(double kuis, double uts, double uas, double rataTugas) {
        double na = 0.0;

        na = 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;

        return na;
    }

    public static String tentukanStatus(double na) {
        String status = "";

        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }

        return status;
    }

    public static void main(String[] args) {
        Scanner Raffa = new Scanner(System.in);
        double kuis, uts, uas;
        double tugas[] = new double[5];
        double totalTugas = 0, rataTugas, na;

        int i, jmlMhs, jmlLulus, jmlTidakLulus;
        char tambah;
        String nama, status;

        jmlMhs = 0;
        jmlLulus = 0;
        jmlTidakLulus = 0;

        do {
            totalTugas = 0;

            System.out.print("Input nama mahasiswa ke-" + (jmlMhs + 1) + " : ");
            nama = Raffa.nextLine();

            System.out.println("\n=== REKAP MAHASISWA ===");
            System.out.println("Jumlah mahasiswa   : " + jmlMhs);
            System.out.println("Jumlah lulus       : " + jmlLulus);
            System.out.println("Jumlah tidak lulus : " + jmlTidakLulus);

            do {
                System.out.print("Input nilai kuis  : ");
                kuis = Raffa.nextDouble();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid");
                }

            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Input nilai UAS  : ");
                uas = Raffa.nextDouble();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid");
                }

            } while (uas < 0 || uas > 100);

            do {
                System.out.print("Input nilai UTS  : ");
                uts = Raffa.nextDouble();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid");
                }

            } while (uts < 0 || uts > 100);

            System.out.println("Input TUGAS :");
            for (int j = 0; j < tugas.length; j++) {
                do {
                    System.out.print("Masukkan nilai tugas ke - " + (j + 1) + " : ");
                    tugas[j] = Raffa.nextDouble();

                    if (tugas[j] < 0 || tugas[j] > 100) {
                        System.out.println("Nilai tidak valid");
                    }
                } while (tugas[j] < 0 || tugas[j] > 100);

                totalTugas += tugas[j];
            }

            rataTugas = totalTugas / tugas.length;
            System.out.println("Rata rata nilai tugas : " + rataTugas);

            na = hitungNa(kuis, uts, uas, rataTugas);
            System.out.println("Nilai Akhir : " + na);

            status = tentukanStatus(na);
            System.out.println("Status : " + status);

            jmlMhs++;
            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

            System.out.print("Mau tambah? (y/t): ");
            tambah = Raffa.next().charAt(0);
            Raffa.nextLine();

        } while (tambah == 'y' || tambah == 'Y');

        Raffa.close();
    }
}