package Pertemuan14;

public class PengunjungCafeNo15 {
    static void daftarPengunjung(String... namaPengunjung, int nomorMeja) {
        System.out.println("Meja ke-" + nomorMeja);
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", 1);
    }
}