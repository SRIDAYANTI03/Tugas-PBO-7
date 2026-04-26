/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sri Dayanti
 */
import java.util.Scanner;
public class TokoSerbaAda {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] kode = new String[10];
        String[] nama = new String[10];
        int[] harga = new int[10];
        int[] jumlah = new int[10];
        int[] total = new int[10];

        int n, totalBayar = 0;

        System.out.println("TOKO SERBA ADA");
        System.out.println("***********************");

        System.out.print("Masukkan Item Barang : ");
        n = input.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nData ke " + (i + 1));
            System.out.print("Masukkan Kode : ");
            kode[i] = input.next();

            System.out.print("Masukkan jumlah Beli : ");
            jumlah[i] = input.nextInt();

            // Penentuan nama & harga (alat tulis)
            switch (kode[i]) {
                case "a001":
                    nama[i] = "Buku";
                    harga[i] = 3000;
                    break;
                case "a002":
                    nama[i] = "Pensil";
                    harga[i] = 4000;
                    break;
                case "a003":
                    nama[i] = "Pulpen";
                    harga[i] = 5000;
                    break;
                case "a004":
                    nama[i] = "Penghapus";
                    harga[i] = 2000;
                    break;
                case "a005":
                    nama[i] = "Penggaris";
                    harga[i] = 3500;
                    break;
                default:
                    nama[i] = "Tidak Ada";
                    harga[i] = 0;
            }

            total[i] = harga[i] * jumlah[i];
            totalBayar += total[i];
        }

        // Output tabel
        System.out.println("\nTOKO SERBA ADA");
        System.out.println("==============================================================");
        System.out.printf("%-3s %-6s %-12s %-8s %-12s %-12s\n",
                "No", "Kode", "Nama", "Harga", "Jumlah", "Total");
        System.out.println("==============================================================");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-3d %-6s %-12s %-8d %-12d %-12d\n",
                    (i + 1), kode[i], nama[i], harga[i], jumlah[i], total[i]);
        }

        System.out.println("==============================================================");
        System.out.println("Total Bayar : " + totalBayar);
    }
}
