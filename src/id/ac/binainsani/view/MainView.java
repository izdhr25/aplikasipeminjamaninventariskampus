package id.ac.binainsani.view;

import id.ac.binainsani.service.BarangService;
import id.ac.binainsani.service.PenggunaService;
import id.ac.binainsani.service.PeminjamanService;
import id.ac.binainsani.service.PengembalianService;
import id.ac.binainsani.service.DendaService;
import id.ac.binainsani.service.BarangRusakHilangService;

import java.util.Scanner;

public class MainView {
    private BarangService barangService;
    private PenggunaService penggunaService;
    private PeminjamanService peminjamanService;
    private PengembalianService pengembalianService;
    private DendaService dendaKeterlambatanService;
    private BarangRusakHilangService dendaKerusakanHilangService;

    private BarangView barangView;
    private PenggunaView penggunaView;
    private PeminjamanView peminjamanView;
    private PengembalianView pengembalianView;
    private DendaKerusakanView dendaKerusakanView;
    private DendaKeterlambatanView dendaKeterlambatanView;

    private Scanner scanner;

    public MainView() {
        // Initialize Services
        this.barangService = new BarangService();
        this.penggunaService = new PenggunaService();
        this.peminjamanService = new PeminjamanService(barangService); // PeminjamanService butuh BarangService
        this.dendaKeterlambatanService = new DendaService(); // DendaService untuk keterlambatan
        this.dendaKerusakanHilangService = new BarangRusakHilangService(); // DendaService untuk rusak/hilang
        this.pengembalianService = new PengembalianService(peminjamanService, barangService,
                                                        dendaKerusakanHilangService, dendaKeterlambatanService);

        // Initialize Views, passing their respective services
        this.barangView = new BarangView(barangService);
        this.penggunaView = new PenggunaView(penggunaService);
        this.peminjamanView = new PeminjamanView(peminjamanService, barangService, penggunaService);
        this.pengembalianView = new PengembalianView(pengembalianService, peminjamanService); // PengembalianView butuh PeminjamanService
        this.dendaKerusakanView = new DendaKerusakanView(dendaKerusakanHilangService, barangService, penggunaService);
        this.dendaKeterlambatanView = new DendaKeterlambatanView(dendaKeterlambatanService);

        this.scanner = new Scanner(System.in);
    }

    public void displayMainMenu() {
        int choice;
        do {
            System.out.println("\n========== SISTEM PEMINJAMAN INVENTARIS BARANG KAMPUS ==========");
            System.out.println("1. Manajemen Pengguna");
            System.out.println("2. Manajemen Barang");
            System.out.println("3. Manajemen Peminjaman");
            System.out.println("4. Manajemen Pengembalian");
            System.out.println("5. Manajemen Denda Keterlambatan");
            System.out.println("6. Manajemen Denda Kerusakan/Kehilangan");
            System.out.println("0. Keluar Aplikasi");
            System.out.print("Pilih menu: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    penggunaView.displayMenu();
                    break;
                case 2:
                    barangView.displayMenu();
                    break;
                case 3:
                    peminjamanView.displayMenu();
                    break;
                case 4:
                    pengembalianView.displayMenu();
                    break;
                case 5:
                    dendaKeterlambatanView.displayMenu();
                    break;
                case 6:
                    dendaKerusakanView.displayMenu();
                    break;
                case 0:
                    System.out.println("Terima kasih! Aplikasi berakhir.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        } while (choice != 0);

        scanner.close(); // Tutup scanner saat aplikasi berakhir
    }
}