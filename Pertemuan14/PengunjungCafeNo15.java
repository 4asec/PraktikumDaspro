package Pertemuan14;

public class PengunjungCafeNo15 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja ke-" + nomorMeja + " - Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");

        System.out.println("Total 1 item : Rp" + hitungTotalBelanja(15000));
        System.out.println("Total 3 item : Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total 5 item : Rp" + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}