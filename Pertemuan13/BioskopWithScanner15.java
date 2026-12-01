package Pertemuan13;
import java.util.Scanner;

public class BioskopWithScanner15 {
    public static void main(String[] args) {
        Scanner Raffa = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("\n=== MENU BIOSKOP ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu (1-3): ");
            menu = Raffa.nextInt();
            Raffa.nextLine();

            if (menu == 1) {
                while (true) {
                    System.out.print("Masukkan nama: ");
                    nama = Raffa.nextLine();

                    while (true) {
                        System.out.print("Masukkan baris (1-4): ");
                        baris = Raffa.nextInt();
                        System.out.print("Masukkan kolom (1-2): ");
                        kolom = Raffa.nextInt();
                        Raffa.nextLine();

                        if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                            System.out.println("Nomor baris atau kolom tidak tersedia! Silakan masukkan ulang.");
                        } else {
                            penonton[baris - 1][kolom - 1] = nama;
                            break;
                        }
                    }

                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = Raffa.nextLine();
                    if (pilihan.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            } else if (menu == 2) {
                System.out.println("\n=== DAFTAR PENONTON ===");
                for (int i = 0; i < penonton.length; i++) {
                    System.out.print("Baris ke-" + (i + 1) + ": ");
                    for (int j = 0; j < penonton[i].length; j++) {
                        System.out.print(penonton[i][j] + (j < penonton[i].length - 1 ? ", " : ""));
                    }
                    System.out.println();
                }
            } else if (menu == 3) {
                System.out.println("Terima kasih, program selesai.");
                break;
            } else {
                System.out.println("Menu tidak valid!");
            }
        }
        Raffa.close();
    }
}
