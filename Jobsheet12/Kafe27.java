package Jobsheet12;
import java.util.Scanner;

public class Kafe27 {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        System.out.println(" ===== MENU RESTO KAFE ===== ");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("=========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga27(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }


    public static double hitungDiskon(int totalBayar, String kodePromo, boolean isMember) {
        double jumdisAw = 0;
        double jumdisAk = 0;
        double diskonAwal = 0;
        double diskonAkhir = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            jumdisAw = totalBayar * 0.5;
            diskonAwal = totalBayar - jumdisAw;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            jumdisAw = totalBayar * 0.3;
            diskonAwal = totalBayar - jumdisAw;
        } else {
            System.out.println("Kode promo invalid");
            diskonAwal = totalBayar;
        }

        if (isMember) {
            jumdisAk = diskonAwal * 0.1;
            diskonAkhir = diskonAwal - jumdisAk;
        } else {
            diskonAkhir = diskonAwal;
        }

        return diskonAkhir;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isMember = true;
        String lain;
        int totalBayar = 0;

        Menu("Andi", isMember);

        do {
            System.out.print("\nMasukkan nomor menu yang ingin anda pesan: ");
            int pilihanMenu = sc.nextInt();
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();
            sc.nextLine();
            totalBayar += hitungTotalHarga27(pilihanMenu, banyakItem);
            System.out.print("Apakah ingin beli item lain? (y/n): ");
            lain = sc.nextLine();
        } while (lain.equalsIgnoreCase("Y"));

        System.out.print("Masukkan kode promo: ");
        String promo = sc.nextLine();

        double diskonAkhir = hitungDiskon(totalBayar, promo, isMember);
        double totaldiskon = totalBayar - diskonAkhir;

        System.out.println("Harga awal: Rp " + totalBayar);
        System.out.println("Total diskon: Rp " + totaldiskon);
        System.out.println("Total bayar: Rp " + diskonAkhir);
        sc.close();
    }
}