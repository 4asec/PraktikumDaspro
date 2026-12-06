package Pertemuan14;
import java.util.Scanner;

public class KafeNo15 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskonPromo = 0;
        if (kodePromo.equals("DISKON50")) {
            diskonPromo = (total * 50) / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskonPromo = (total * 30) / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        int diskonMember = 0;
        if (isMember) {
            diskonMember = (total * 10) / 100;
        }

        return diskonPromo + diskonMember;
    }

    public static void main(String[] args) {
        Scanner Raffa = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = Raffa.nextLine();
        System.out.print("Apakah member? (y/n): ");
        String memberInput = Raffa.nextLine();
        boolean isMember = memberInput.equalsIgnoreCase("y");
        System.out.print("Masukkan jam kunjung (0-23): ");
        int jam = Raffa.nextInt();

        System.out.println();
        Menu(nama, isMember, jam);

        int totalKeseluruhan = 0;
        while (true) {
            int pilihanMenu;
            while (true) {
                System.out.print("\nMasukkan nomor menu yang ingin Anda pesan (1-6): ");
                pilihanMenu = Raffa.nextInt();
                if (pilihanMenu >= 1 && pilihanMenu <= 6) {
                    break;
                } else {
                    System.out.println("Menu tidak tersedia");
                }
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = Raffa.nextInt();

            totalKeseluruhan += hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);

            Raffa.nextLine();
            System.out.print("Pesan menu lain? (y/n): ");
            String lanjut = Raffa.nextLine();
            if (!lanjut.equalsIgnoreCase("y")) {
                break;
            }
        }

        System.out.print("Masukkan kode promo: ");
        String kodePromo = Raffa.nextLine();

        int besarDiskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
        int totalBayar = totalKeseluruhan - besarDiskon;

        System.out.println("\nTotal harga        : Rp" + totalKeseluruhan);
        System.out.println("Besar diskon       : Rp" + besarDiskon);
        System.out.println("Total harus dibayar: Rp" + totalBayar);

        Raffa.close();
    }
}