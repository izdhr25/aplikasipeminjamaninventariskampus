package id.ac.binainsani.view;

import id.ac.binainsani.model.DendaModel;
import id.ac.binainsani.service.DendaService;
import java.util.ArrayList;
import java.util.Scanner;

public class DendaKeterlambatanView {
    private DendaService dendaService;
    private Scanner scanner;

    public DendaKeterlambatanView(DendaService dendaService) {
        this.dendaService = dendaService;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        int choice;
        do {
            System.out.println("\n--- Menu Denda Keterlambatan ---");
            System.out.println("1. Lihat Semua Denda Keterlambatan");
            System.out.println("2. Cari Denda Berdasarkan ID");
            System.out.println("3. Perbarui Status Pembayaran Denda");
            System.out.println("4. Hapus Denda (HATI-HATI!)");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih opsi: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    lihatSemuaDenda();
                    break;
                case 2:
                    cariDendaById();
                    break;
                case 3:
                    updateStatusPembayaran();
                    break;
                case 4:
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

    private void lihatSemuaDenda() {
        System.out.println("\n--- Daftar Semua Denda Keterlambatan ---");
        ArrayList<DendaModel> allDenda = dendaService.getAllDenda();
        if (allDenda.isEmpty()) {
            System.out.println("Tidak ada denda keterlambatan yang tercatat.");
        } else {
            for (DendaModel denda : allDenda) {
                System.out.println(denda);
            }
        }
    }

    private void cariDendaById() {
        System.out.print("Masukkan ID Denda yang dicari: ");
        String idDenda = scanner.nextLine();
        DendaModel denda = dendaService.getDendaById(idDenda);
        if (denda != null) {
            System.out.println("Denda ditemukan: " + denda);
        } else {
            System.out.println("Denda dengan ID " + idDenda + " tidak ditemukan.");
        }
    }

    private void updateStatusPembayaran() {
        System.out.print("Masukkan ID Denda yang statusnya ingin diperbarui: ");
        String idDenda = scanner.nextLine();
        System.out.print("Status Pembayaran (true/false - sudah dibayar/belum): ");
        boolean status = scanner.nextBoolean();
        scanner.nextLine();

        dendaService.updateStatusPembayaran(idDenda, status);
    }

    private void hapusDenda() {
        System.out.print("Masukkan ID Denda yang ingin dihapus: ");
        String idDenda = scanner.nextLine();
        dendaService.hapusDenda(idDenda);
    }
}