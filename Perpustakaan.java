package com.mycompany.vidyachan;

import java.util.Scanner;

public class Perpustakaan {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama, id, namaBuku, kodeBuku;
        boolean validNama, validID, validKode, cocok;

        System.out.println("=== PEMINJAMAN BUKU PERPUSTAKAAN ===");

        System.out.println("\n=== DAFTAR BUKU ===");
        System.out.println("1. Hujan - BK-1234");
        System.out.println("2. Negeri Para Bedebah - BK-2345");
        System.out.println("3. Laut Bercerita - BK-3456");
        System.out.println("4. Dilan 1990 - BK-4567");
        System.out.println("5. Perahu Kertas - BK-5678");

        do {
            System.out.print("\nNama Anggota: ");
            nama = input.nextLine();
            validNama = nama.matches("[A-Z][a-z]{2,}( [A-Z][a-z]{2,})*");
            if (!validNama) {
                System.out.println("Nama TIDAK VALID!");
            }
        } while (!validNama);

        do {
            System.out.print("ID Anggota (AGT-001): ");
            id = input.nextLine();
            validID = id.matches("AGT-(00[1-9]|0[1-9][0-9]|[1-9][0-9][0-9])");
            if (!validID) {
                System.out.println("ID TIDAK VALID!");
            }
        } while (!validID);

        do {
            System.out.print("Masukkan Nama Buku: ");
            namaBuku = input.nextLine();
            cocok = namaBuku.matches("(?i)(Hujan|Negeri Para Bedebah|Laut Bercerita|Dilan 1990|Perahu Kertas)");
            if (!cocok) {
                System.out.println("Nama buku tidak ada!");
            }
        } while (!cocok);

        do {
            System.out.print("Masukkan Kode Buku: ");
            kodeBuku = input.nextLine();
            validKode = kodeBuku.matches("BK-[0-9]{4}");

            cocok =
                (namaBuku.equalsIgnoreCase("Hujan") && kodeBuku.equals("BK-1234")) ||
                (namaBuku.equalsIgnoreCase("Negeri Para Bedebah") && kodeBuku.equals("BK-2345")) ||
                (namaBuku.equalsIgnoreCase("Laut Bercerita") && kodeBuku.equals("BK-3456")) ||
                (namaBuku.equalsIgnoreCase("Dilan 1990") && kodeBuku.equals("BK-4567")) ||
                (namaBuku.equalsIgnoreCase("Perahu Kertas") && kodeBuku.equals("BK-5678"));

            if (!validKode) {
                System.out.println("Format kode salah! (BK-1234)");
            } else if (!cocok) {
                System.out.println("Kode tidak sesuai dengan buku!");
            }

        } while (!validKode || !cocok);

        System.out.println("\n=== DATA PEMINJAMAN ===");
        System.out.println("Nama Anggota : " + nama);
        System.out.println("ID Anggota   : " + id);
        System.out.println("Buku         : " + namaBuku);
        System.out.println("Kode Buku    : " + kodeBuku);
        System.out.println("\nPeminjaman BERHASIL");
    }
}