package Pertemuan14;
import java.util.Scanner;

public class HitungBalokNo15 {
    public static void main(String[] args) {
        Scanner Raffa = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = Raffa.nextInt();
        System.out.println("Masukkan lebar");
        l = Raffa.nextInt();
        System.out.println("Masukkan tinggi");
        t = Raffa.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah " + L);
        vol = p * l * t;
        System.out.println("Volume balok adalah " + vol);

        Raffa.close();
    }
}