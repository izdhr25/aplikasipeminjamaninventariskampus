package id.ac.binainsani.view;

import id.ac.binainsani.model.BarangModel;
import id.ac.binainsani.model.PenggunaModel;
import id.ac.binainsani.model.BarangRusakHilangModel;
import id.ac.binainsani.service.BarangRusakHilangService;
import id.ac.binainsani.service.BarangService;
import id.ac.binainsani.service.PenggunaService;
import java.util.ArrayList;
import java.util.Scanner;

public class DendaKerusakanView {
    private BarangRusakHilangService dendaService;
    private BarangService barangService;
    private PenggunaService penggunaService;
    private Scanner scanner;

    public DendaKerusakanView(BarangRusakHilangService dendaService, BarangService barangService, PenggunaService penggunaService) {
        this.dendaService = dendaService;
        this.barangService = barangService;
        this.penggunaService = penggunaService;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        int choice;
        do {
            System.out.println("\n--- Menu Denda Kerusakan/Kehilangan ---");
            System.out.println("1. Tambah Denda Baru (Manual)"); // Biasanya otomatis dari pengembalian
            System.out.println("2. Lihat Semua Denda");
            System.out.println("3. Cari Denda Berdasarkan ID");
            System.out.println("4. Cari Denda Berdasarkan ID Peminjam");
            System.out.println("5. Perbarui Status Penggantian Denda");
            System.out.println("6. Hapus Denda");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih opsi: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    tambahDenda();
                    break;
                case 2:
                    lihatSemuaDenda();
                    break;
                case 3:
                    cariDendaById();
                    break;
                case 4:
                    cariDendaByPeminjam();
                    break;
                case 5:
                    updateStatusDenda();
                    break;
                case 6:
                    hapusDenda();
                    break;
                case 0:
                    System.out.println("Kembali ke Menu Utama...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (choice != 0);
    }

    private void tambahDenda() {
        System.out.println("\n--- Tambah Denda Baru ---");
        System.out.print("Masukkan ID Barang yang rusak/hilang: ");
        String idBarang = scanner.nextLine();
        BarangModel barang = barangService.getBarangById(idBarang);
        if (barang == null) {
            System.out.println("Barang dengan ID " + idBarang + " tidak ditemukan.");
            return;
        }

        System.out.print("Masukkan ID Peminjam yang bertanggung jawab: ");
        String idPeminjam = scanner.nextLine();
        PenggunaModel peminjam = penggunaService.getPenggunaById(idPeminjam);
        if (peminjam == null) {
            System.out.println("Peminjam dengan ID " + idPeminjam + " tidak ditemukan.");
            return;
        }

        System.out.print("Masukkan Tanggal Kejadian (dd-MM-yyyy): ");
        String tanggal = scanner.nextLine();

        System.out.print("Jenis Kerusakan (Rusak/Hilang): ");
        String jenis = scanner.nextLine();

        dendaService.tambahDendaKerusakan(barang, peminjam, tanggal, jenis);
    }

    private void lihatSemuaDenda() {
        System.out.println("\n--- Daftar Semua Denda Kerusakan/Kehilangan ---");
        ArrayList<BarangRusakHilangModel> allDenda = dendaService.getAllDendaKerusakan();
        if (allDenda.isEmpty()) {
            System.out.println("Tidak ada denda kerusakan/kehilangan yang tercatat.");
        } else {
            for (BarangRusakHilangModel denda : allDenda) {
                System.out.println(denda);
            }
        }
    }

    private void cariDendaById() {
        System.out.print("Masukkan ID Denda yang dicari: ");
        String idDenda = scanner.nextLine();
        BarangRusakHilangModel denda = dendaService.getDendaKerusakanById(idDenda);
        if (denda != null) {
            System.out.println("Denda ditemukan: " + denda);
        } else {
            System.out.println("Denda dengan ID " + idDenda + " tidak ditemukan.");
        }
    }

    private void cariDendaByPeminjam() {
        System.out.print("Masukkan ID Peminjam untuk mencari denda: ");
        String idPeminjam = scanner.nextLine();
        ArrayList<BarangRusakHilangModel> dendaPeminjam = dendaService.getDendaKerusakanByPeminjam(idPeminjam);
        if (dendaPeminjam.isEmpty()) {
            System.out.println("Tidak ada denda kerusakan/kehilangan untuk peminjam dengan ID " + idPeminjam + ".");
        } else {
            System.out.println("Denda untuk Peminjam " + idPeminjam + ":");
            for (BarangRusakHilangModel denda : dendaPeminjam) {
                System.out.println(denda);
            }
        }
    }

    private void updateStatusDenda() {
        System.out.print("Masukkan ID Denda yang statusnya ingin diperbarui: ");
        String idDenda = scanner.nextLine();
        System.out.print("Status Penggantian (true/false - sudah diganti/belum): ");
        boolean status = scanner.nextBoolean();
        scanner.nextLine();

        dendaService.updateStatusPenggantian(idDenda, status);
    }

    private void hapusDenda() {
        System.out.print("Masukkan ID Denda yang ingin dihapus: ");
        String idDenda = scanner.nextLine();
        dendaService.hapusDendaKerusakan(idDenda);
    }
}