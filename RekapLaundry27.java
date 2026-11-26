import java.util.Scanner;

public class RekapLaundry27 {
    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] layanan, int jumlahHari) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("Input berat cucian (kg) untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("  Hari ke-" + (j + 1) + ": ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] harga, int jumlahHari) {
        System.out.println("\n--- Tabel Rekap Berat Cucian (kg) ---");
        System.out.printf("%-15s | %-10s |", "Layanan", "Harga/kg");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf(" %-9s |", "Hari ke-" + (j + 1));
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s | Rp%-8d |", layanan[i], harga[i]);
            for (int j = 0; j < jumlahHari; j++) {
                System.out.printf(" %-9d |", data[i][j]);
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

    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int maxBerat = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int beratSaatIni = totalPerLayanan(data, i);
            if (beratSaatIni > maxBerat) {
                maxBerat = beratSaatIni;
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi : " + layanan[idxMax] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHariMax = 0;
        int maxBeratHari = 0;

        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariMax = j;
            }
        }
        return idxHariMax;
    }

    static void hitungDanTampilPendapatan(int[][] data, String[] layanan, int[] harga, int jumlahHari) {
        System.out.println("\n--- Rekap Pendapatan ---");
        int totalSemuaPendapatan = 0;
        for (int i = 0; i < layanan.length; i++) {
            int totalBerat = totalPerLayanan(data, i);
            int pendapatan = totalBerat * harga[i];
            totalSemuaPendapatan += pendapatan;
            System.out.printf("%-15s : Rp%,d\n", layanan[i], pendapatan);
        }
        System.out.printf("Total Pendapatan (%d Hari) : Rp%,d\n", jumlahHari, totalSemuaPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        int[][] dataCucian = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            sc.nextLine();
            System.out.print("Masukkan nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Masukkan harga per kg untuk " + layanan[i] + ": ");
            harga[i] = sc.nextInt();
        }

        inputData(dataCucian, layanan, jmlHari);
        tampilTabel(dataCucian, layanan, harga, jmlHari);

        System.out.println();
        tampilLayananTertinggi(dataCucian, layanan);
        int idxSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk                        : Hari ke-" + (idxSibuk + 1));

        hitungDanTampilPendapatan(dataCucian, layanan, harga, jmlHari);
    }
}