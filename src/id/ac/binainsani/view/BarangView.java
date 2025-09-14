package id.ac.binainsani.view;

import id.ac.binainsani.model.BarangModel;
import id.ac.binainsani.service.BarangService;
import java.util.ArrayList;
import java.util.Scanner;

public class BarangView {
    private BarangService barangService;
    private Scanner scanner;

    public BarangView(BarangService barangService) {
        this.barangService = barangService;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        int choice;
        do {
            System.out.println("\n--- Menu Manajemen Barang ---");
            System.out.println("1. Tambah Barang Baru");
            System.out.println("2. Lihat Semua Barang");
            System.out.println("3. Cari Barang Berdasarkan ID");
            System.out.println("4. Perbarui Informasi Barang");
            System.out.println("5. Hapus Barang");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih opsi: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    tambahBarang();
                    break;
                case 2:
                    lihatSemuaBarang();
                    break;
                case 3:
                    cariBarangById();
                    break;
                case 4:
                    updateBarang();
                    break;
                case 5:
                    hapusBarang();
                    break;
                case 0:
                    System.out.println("Kembali ke Menu Utama...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (choice != 0);
    }

    private void tambahBarang() {
        System.out.println("\n--- Tambah Barang Baru ---");
        System.out.print("Masukkan Nama Barang: ");
        String nama = scanner.nextLine();
        System.out.print("Masukkan Jenis Barang: ");
        String jenis = scanner.nextLine();
        System.out.print("Masukkan Harga Barang: ");
        double harga = scanner.nextDouble();
        System.out.print("Masukkan Stok Barang: ");
        int stok = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        barangService.tambahBarang(nama, jenis, harga, stok);
    }

    private void lihatSemuaBarang() {
        System.out.println("\n--- Daftar Semua Barang ---");
        ArrayList<BarangModel> allBarang = barangService.getAllBarang();
        if (allBarang.isEmpty()) {
            System.out.println("Tidak ada barang yang terdaftar.");
        } else {
            for (BarangModel barang : allBarang) {
                System.out.println(barang);
            }
        }
    }

    private void cariBarangById() {
        System.out.print("Masukkan ID Barang yang dicari: ");
        String idBarang = scanner.nextLine();
        BarangModel barang = barangService.getBarangById(idBarang);
        if (barang != null) {
            System.out.println("Barang ditemukan: " + barang);
        } else {
            System.out.println("Barang dengan ID " + idBarang + " tidak ditemukan.");
        }
    }

    private void updateBarang() {
        System.out.println("\n--- Perbarui Informasi Barang ---");
        System.out.print("Masukkan ID Barang yang ingin diperbarui: ");
        String idBarang = scanner.nextLine();
        BarangModel barangToUpdate = barangService.getBarangById(idBarang);

        if (barangToUpdate == null) {
            System.out.println("Barang dengan ID " + idBarang + " tidak ditemukan.");
            return;
        }

        System.out.println("Data Barang Saat Ini: " + barangToUpdate);
        System.out.print("Masukkan Nama Barang Baru (kosongkan jika tidak berubah): ");
        String nama = scanner.nextLine();
        if (nama.isEmpty()) nama = barangToUpdate.getNamaBarang();

        System.out.print("Masukkan Jenis Barang Baru (kosongkan jika tidak berubah): ");
        String jenis = scanner.nextLine();
        if (jenis.isEmpty()) jenis = barangToUpdate.getJenisBarang();

        System.out.print("Masukkan Harga Barang Baru (0 jika tidak berubah): ");
        double harga = scanner.nextDouble();
        if (harga == 0) harga = barangToUpdate.getHargaBarang();

        System.out.print("Masukkan Stok Barang Baru (-1 jika tidak berubah): ");
        int stok = scanner.nextInt();
        if (stok == -1) stok = barangToUpdate.getStok();
        scanner.nextLine(); // Consume newline

        barangService.updateBarang(idBarang, nama, jenis, harga, stok);
    }

    private void hapusBarang() {
        System.out.print("Masukkan ID Barang yang ingin dihapus: ");
        String idBarang = scanner.nextLine();
        barangService.hapusBarang(idBarang);
    }
}