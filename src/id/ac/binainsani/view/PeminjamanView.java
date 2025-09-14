package id.ac.binainsani.view;

import id.ac.binainsani.model.PeminjamanModel;
import id.ac.binainsani.model.BarangModel;
import id.ac.binainsani.model.PenggunaModel;
import id.ac.binainsani.service.PeminjamanService;
import id.ac.binainsani.service.BarangService;
import id.ac.binainsani.service.PenggunaService;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class PeminjamanView {
    private PeminjamanService peminjamanService;
    private BarangService barangService;
    private PenggunaService penggunaService;
    private Scanner scanner;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public PeminjamanView(PeminjamanService peminjamanService, BarangService barangService, PenggunaService penggunaService) {
        this.peminjamanService = peminjamanService;
        this.barangService = barangService;
        this.penggunaService = penggunaService;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        int choice;
        do {
            System.out.println("\n--- Menu Manajemen Peminjaman ---");
            System.out.println("1. Tambah Peminjaman Baru");
            System.out.println("2. Lihat Semua Peminjaman");
            System.out.println("3. Lihat Peminjaman Belum Dikembalikan");
            System.out.println("4. Cari Peminjaman Berdasarkan ID");
            System.out.println("5. Tandai Peminjaman Sudah Dikembalikan (Manual)");
            System.out.println("6. Hapus Peminjaman (HATI-HATI!)");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih opsi: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    tambahPeminjaman();
                    break;
                case 2:
                    lihatSemuaPeminjaman();
                    break;
                case 3:
                    lihatPeminjamanBelumDikembalikan();
                    break;
                case 4:
                    cariPeminjamanById();
                    break;
                case 5:
                    tandaiSudahDikembalikan();
                    break;
                case 6:
                    hapusPeminjaman();
                    break;
                case 0:
                    System.out.println("Kembali ke Menu Utama...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (choice != 0);
    }

    private void tambahPeminjaman() {
        System.out.println("\n--- Tambah Peminjaman Baru ---");
        System.out.print("Masukkan ID Barang yang akan dipinjam: ");
        String idBarang = scanner.nextLine();
        BarangModel barang = barangService.getBarangById(idBarang);
        if (barang == null) {
            System.out.println("Barang dengan ID " + idBarang + " tidak ditemukan.");
            return;
        }
        if (barang.getStok() <= 0) {
            System.out.println("Stok barang " + barang.getNamaBarang() + " tidak tersedia.");
            return;
        }

        System.out.print("Masukkan ID Peminjam: ");
        String idPeminjam = scanner.nextLine();
        PenggunaModel peminjam = penggunaService.getPenggunaById(idPeminjam);
        if (peminjam == null) {
            System.out.println("Peminjam dengan ID " + idPeminjam + " tidak ditemukan.");
            return;
        }

        String tanggalPeminjaman = LocalDate.now().format(dateFormatter); // Otomatis tanggal sekarang
        System.out.println("Tanggal Peminjaman (Otomatis): " + tanggalPeminjaman);

        String tanggalJatuhTempo;
        while (true) {
            System.out.print("Masukkan Tanggal Jatuh Tempo (dd-MM-yyyy): ");
            tanggalJatuhTempo = scanner.nextLine();
            try {
                LocalDate.parse(tanggalJatuhTempo, dateFormatter);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Format tanggal salah. Gunakan dd-MM-yyyy");
            }
        }

        peminjamanService.pinjamBarang(barang, peminjam, tanggalPeminjaman, tanggalJatuhTempo);
    }

    private void lihatSemuaPeminjaman() {
        System.out.println("\n--- Daftar Semua Peminjaman ---");
        ArrayList<PeminjamanModel> allPeminjaman = peminjamanService.getAllPeminjaman();
        if (allPeminjaman.isEmpty()) {
            System.out.println("Tidak ada data peminjaman.");
        } else {
            for (PeminjamanModel peminjaman : allPeminjaman) {
                System.out.println(peminjaman);
            }
        }
    }

    private void lihatPeminjamanBelumDikembalikan() {
        System.out.println("\n--- Daftar Peminjaman Belum Dikembalikan ---");
        ArrayList<PeminjamanModel> belumKembali = peminjamanService.getPeminjamanBelumDikembalikan();
        if (belumKembali.isEmpty()) {
            System.out.println("Semua peminjaman sudah dikembalikan.");
        } else {
            for (PeminjamanModel peminjaman : belumKembali) {
                System.out.println(peminjaman);
            }
        }
    }

    private void cariPeminjamanById() {
        System.out.print("Masukkan ID Peminjaman yang dicari: ");
        String idPeminjaman = scanner.nextLine();
        PeminjamanModel peminjaman = peminjamanService.getPeminjamanById(idPeminjaman);
        if (peminjaman != null) {
            System.out.println("Peminjaman ditemukan: " + peminjaman);
        } else {
            System.out.println("Peminjaman dengan ID " + idPeminjaman + " tidak ditemukan.");
        }
    }

    private void tandaiSudahDikembalikan() {
        System.out.print("Masukkan ID Peminjaman yang ingin ditandai sudah dikembalikan: ");
        String idPeminjaman = scanner.nextLine();
        peminjamanService.markAsReturned(idPeminjaman);
    }

    private void hapusPeminjaman() {
        System.out.print("Masukkan ID Peminjaman yang ingin dihapus: ");
        String idPeminjaman = scanner.nextLine();
        peminjamanService.hapusPeminjaman(idPeminjaman);
    }
}