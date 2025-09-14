package id.ac.binainsani.view;

import id.ac.binainsani.model.PengembalianModel;
import id.ac.binainsani.model.PeminjamanModel;
import id.ac.binainsani.service.PengembalianService;
import id.ac.binainsani.service.PeminjamanService; // Untuk mendapatkan data peminjaman
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class PengembalianView {
    private PengembalianService pengembalianService;
    private PeminjamanService peminjamanService; // Digunakan untuk menampilkan daftar peminjaman yang bisa dikembalikan
    private Scanner scanner;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public PengembalianView(PengembalianService pengembalianService, PeminjamanService peminjamanService) {
        this.pengembalianService = pengembalianService;
        this.peminjamanService = peminjamanService;
        this.scanner = new Scanner(System.in);
    }

    public void displayMenu() {
        int choice;
        do {
            System.out.println("\n--- Menu Manajemen Pengembalian ---");
            System.out.println("1. Proses Pengembalian Barang");
            System.out.println("2. Lihat Semua Pengembalian");
            System.out.println("3. Cari Pengembalian Berdasarkan ID");
            System.out.println("4. Perbarui Status Pembayaran Denda (jika ada)");
            System.out.println("5. Hapus Pengembalian (HATI-HATI!)");
            System.out.println("0. Kembali ke Menu Utama");
            System.out.print("Pilih opsi: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    prosesPengembalian();
                    break;
                case 2:
                    lihatSemuaPengembalian();
                    break;
                case 3:
                    cariPengembalianById();
                    break;
                case 4:
                    updateStatusPembayaranDenda();
                    break;
                case 5:
                    hapusPengembalian();
                    break;
                case 0:
                    System.out.println("Kembali ke Menu Utama...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (choice != 0);
    }

    private void prosesPengembalian() {
        System.out.println("\n--- Proses Pengembalian Barang ---");
        System.out.println("Peminjaman yang belum dikembalikan:");
        ArrayList<PeminjamanModel> belumKembali = peminjamanService.getPeminjamanBelumDikembalikan();
        if (belumKembali.isEmpty()) {
            System.out.println("Tidak ada peminjaman yang perlu dikembalikan saat ini.");
            return;
        }
        for (PeminjamanModel p : belumKembali) {
            System.out.println(p);
        }

        System.out.print("Masukkan ID Peminjaman yang akan dikembalikan: ");
        String idPeminjaman = scanner.nextLine();

        String tanggalPengembalian;
        while (true) {
            System.out.print("Masukkan Tanggal Pengembalian (dd-MM-yyyy): ");
            tanggalPengembalian = scanner.nextLine();
            try {
                LocalDate.parse(tanggalPengembalian, dateFormatter);
                break;
            } catch (DateTimeParseException e) {
                System.out.println("Format tanggal salah. Gunakan dd-MM-yyyy");
            }
        }

        System.out.print("Masukkan Kondisi Barang Saat Kembali (Baik/Rusak/Hilang): ");
        String kondisiBarang = scanner.nextLine();

        pengembalianService.prosesPengembalian(idPeminjaman, tanggalPengembalian, kondisiBarang);
    }

    private void lihatSemuaPengembalian() {
        System.out.println("\n--- Daftar Semua Pengembalian ---");
        ArrayList<PengembalianModel> allPengembalian = pengembalianService.getAllPengembalian();
        if (allPengembalian.isEmpty()) {
            System.out.println("Tidak ada data pengembalian.");
        } else {
            for (PengembalianModel pengembalian : allPengembalian) {
                System.out.println(pengembalian);
            }
        }
    }

    private void cariPengembalianById() {
        System.out.print("Masukkan ID Pengembalian yang dicari: ");
        String idPengembalian = scanner.nextLine();
        PengembalianModel pengembalian = pengembalianService.getPengembalianById(idPengembalian);
        if (pengembalian != null) {
            System.out.println("Pengembalian ditemukan: " + pengembalian);
        } else {
            System.out.println("Pengembalian dengan ID " + idPengembalian + " tidak ditemukan.");
        }
    }

    private void updateStatusPembayaranDenda() {
        System.out.print("Masukkan ID Pengembalian yang terkait: ");
        String idPengembalian = scanner.nextLine();
        PengembalianModel pengembalian = pengembalianService.getPengembalianById(idPengembalian);

        if (pengembalian == null) {
            System.out.println("Pengembalian dengan ID " + idPengembalian + " tidak ditemukan.");
            return;
        }

        System.out.println("Pilih denda yang ingin diperbarui:");
        if (pengembalian.getDendaKeterlambatan() != null) {
            System.out.println("1. Denda Keterlambatan (ID: " + pengembalian.getDendaKeterlambatan().getIdDenda() + ")");
        }
        if (pengembalian.getDendaKerusakanHilang() != null) {
            System.out.println("2. Denda Kerusakan/Hilang (ID: " + pengembalian.getDendaKerusakanHilang().getIdDendaKerusakan() + ")");
        }
        System.out.println("0. Kembali");
        System.out.print("Pilihan: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        String idDendaToUpdate = null;
        if (choice == 1 && pengembalian.getDendaKeterlambatan() != null) {
            idDendaToUpdate = pengembalian.getDendaKeterlambatan().getIdDenda();
        } else if (choice == 2 && pengembalian.getDendaKerusakanHilang() != null) {
            idDendaToUpdate = pengembalian.getDendaKerusakanHilang().getIdDendaKerusakan();
        } else {
            System.out.println("Pilihan tidak valid atau tidak ada denda terkait.");
            return;
        }

        if (idDendaToUpdate != null) {
            System.out.print("Apakah sudah dibayar/diganti? (true/false): ");
            boolean status = scanner.nextBoolean();
            scanner.nextLine();
            pengembalianService.updateStatusDendaPengembalian(idPengembalian, idDendaToUpdate);
        }
    }

    private void hapusPengembalian() {
        System.out.print("Masukkan ID Pengembalian yang ingin dihapus: ");
        String idPengembalian = scanner.nextLine();
        pengembalianService.hapusPengembalian(idPengembalian);
    }
}