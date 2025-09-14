package id.ac.binainsani.view;

import id.ac.binainsani.model.PenggunaModel;
import id.ac.binainsani.service.PenggunaService;
import java.util.ArrayList;
import java.util.Scanner;

public class PenggunaView {
    private PenggunaService penggunaService;
    private Scanner scanner;

    public PenggunaView(PenggunaService penggunaService) {
        this.penggunaService = penggunaService;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        int choice;
        do {
            System.out.println("\n--- Menu Manajemen Pengguna ---");
            System.out.println("1. Tambah Pengguna Baru");
            System.out.println("2. Lihat Semua Pengguna");
            System.out.println("3. Cari Pengguna Berdasarkan ID");
            System.out.println("4. Perbarui Informasi Pengguna");
            System.out.println("5. Hapus Pengguna");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih opsi: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    tambahPengguna();
                    break;
                case 2:
                    lihatSemuaPengguna();
                    break;
                case 3:
                    cariPenggunaById();
                    break;
                case 4:
                    updatePengguna();
                    break;
                case 5:
                    hapusPengguna();
                    break;
                case 0:
                    System.out.println("Kembali ke Menu Utama...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (choice != 0);
    }

    private void tambahPengguna() {
        System.out.println("\n--- Tambah Pengguna Baru ---");
        System.out.print("Masukkan Nama Pengguna: ");
        String nama = scanner.nextLine();
        System.out.print("Masukkan Alamat Pengguna: ");
        String alamat = scanner.nextLine();
        System.out.print("Masukkan Nomor Telepon: ");
        String telp = scanner.nextLine();
        System.out.print("Masukkan Role (Mahasiswa/Dosen/Staff): ");
        String role = scanner.nextLine();

        penggunaService.tambahPengguna(nama, alamat, telp, role);
    }

    private void lihatSemuaPengguna() {
        System.out.println("\n--- Daftar Semua Pengguna ---");
        ArrayList<PenggunaModel> allPengguna = penggunaService.getAllPengguna();
        if (allPengguna.isEmpty()) {
            System.out.println("Tidak ada pengguna yang terdaftar.");
        } else {
            for (PenggunaModel pengguna : allPengguna) {
                System.out.println(pengguna);
            }
        }
    }

    private void cariPenggunaById() {
        System.out.print("Masukkan ID Pengguna yang dicari: ");
        String idPengguna = scanner.nextLine();
        PenggunaModel pengguna = penggunaService.getPenggunaById(idPengguna);
        if (pengguna != null) {
            System.out.println("Pengguna ditemukan: " + pengguna);
        } else {
            System.out.println("Pengguna dengan ID " + idPengguna + " tidak ditemukan.");
        }
    }

    private void updatePengguna() {
        System.out.println("\n--- Perbarui Informasi Pengguna ---");
        System.out.print("Masukkan ID Pengguna yang ingin diperbarui: ");
        String idPengguna = scanner.nextLine();
        PenggunaModel penggunaToUpdate = penggunaService.getPenggunaById(idPengguna);

        if (penggunaToUpdate == null) {
            System.out.println("Pengguna dengan ID " + idPengguna + " tidak ditemukan.");
            return;
        }

        System.out.println("Data Pengguna Saat Ini: " + penggunaToUpdate);
        System.out.print("Masukkan Nama Pengguna Baru (kosongkan jika tidak berubah): ");
        String nama = scanner.nextLine();
        if (nama.isEmpty()) nama = penggunaToUpdate.getNamaPengguna();

        System.out.print("Masukkan Alamat Baru (kosongkan jika tidak berubah): ");
        String alamat = scanner.nextLine();
        if (alamat.isEmpty()) alamat = penggunaToUpdate.getAlamat();

        System.out.print("Masukkan Nomor Telepon Baru (kosongkan jika tidak berubah): ");
        String telp = scanner.nextLine();
        if (telp.isEmpty()) telp = penggunaToUpdate.getNoTelepon();

        System.out.print("Masukkan Role Baru (kosongkan jika tidak berubah): ");
        String role = scanner.nextLine();
        if (role.isEmpty()) role = penggunaToUpdate.getRole();

        penggunaService.updatePengguna(idPengguna, nama, alamat, telp, role);
    }

    private void hapusPengguna() {
        System.out.print("Masukkan ID Pengguna yang ingin dihapus: ");
        String idPengguna = scanner.nextLine();
        penggunaService.hapusPengguna(idPengguna);
    }
}