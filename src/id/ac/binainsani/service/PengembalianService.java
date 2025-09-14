package id.ac.binainsani.service;

import id.ac.binainsani.model.PengembalianModel;
import id.ac.binainsani.model.PeminjamanModel;
import id.ac.binainsani.model.BarangModel;
import id.ac.binainsani.model.DendaModel;
import id.ac.binainsani.model.BarangRusakHilangModel;
import id.ac.binainsani.service.PeminjamanService;
import id.ac.binainsani.service.BarangService;
import id.ac.binainsani.service.BarangRusakHilangService;
import id.ac.binainsani.service.DendaService; // Untuk denda keterlambatan

import java.util.ArrayList;
import java.util.Iterator;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PengembalianService {
    private ArrayList<PengembalianModel> daftarPengembalian;
    private PeminjamanService peminjamanService;
    private BarangService barangService;
    private BarangRusakHilangService dendaKerusakanHilangService;
    private DendaService dendaKeterlambatanService; // Untuk denda keterlambatan
    private int nextId = 1;

    public PengembalianService(PeminjamanService peminjamanService, BarangService barangService, BarangRusakHilangService dendaKerusakanHilangService, DendaService dendaKeterlambatanService) {
        this.daftarPengembalian = new ArrayList<>();
        this.peminjamanService = peminjamanService;
        this.barangService = barangService;
        this.dendaKerusakanHilangService = dendaKerusakanHilangService;
        this.dendaKeterlambatanService = dendaKeterlambatanService;
    }

    // CREATE (Proses Pengembalian)
    public PengembalianModel prosesPengembalian(String idPeminjaman, String tanggalPengembalian, String kondisiBarang) {
        PeminjamanModel peminjaman = peminjamanService.getPeminjamanById(idPeminjaman);
        if (peminjaman == null) {
            System.out.println("Peminjaman dengan ID " + idPeminjaman + " tidak ditemukan.");
            return null;
        }
        if (peminjaman.isSudahDikembalikan()) {
            System.out.println("Barang dari peminjaman " + idPeminjaman + " sudah dikembalikan sebelumnya.");
            return null;
        }

        String idPengembalian = "KMB-" + String.format("%03d", nextId++);
        PengembalianModel pengembalian = new PengembalianModel(idPengembalian, peminjaman, tanggalPengembalian, kondisiBarang);

        // 1. Tambah stok barang
        barangService.tambahStok(peminjaman.getBarang(), 1);

        // 2. Tandai peminjaman sudah dikembalikan
        peminjamanService.markAsReturned(idPeminjaman);

        // 3. Cek denda keterlambatan
        long keterlambatanHari = peminjamanService.hitungKeterlambatanHari(
                                    peminjaman.getTanggalJatuhTempo(), tanggalPengembalian);
        if (keterlambatanHari > 0) {
            // Asumsi Rp 1000 per hari keterlambatan
            double jumlahDendaKeterlambatan = keterlambatanHari * 1000;
            DendaModel denda = dendaKeterlambatanService.tambahDenda(peminjaman, "Keterlambatan", jumlahDendaKeterlambatan);
            pengembalian.setDendaKeterlambatan(denda);
            System.out.println("Denda keterlambatan " + keterlambatanHari + " hari, sebesar Rp" + jumlahDendaKeterlambatan + ".");
        }

        // 4. Cek denda kerusakan/kehilangan
        if (kondisiBarang.equalsIgnoreCase("Rusak") || kondisiBarang.equalsIgnoreCase("Hilang")) {
            BarangModel barangRusak = peminjaman.getBarang();
            BarangRusakHilangModel dendaRusakHilang = dendaKerusakanHilangService.tambahDendaKerusakan(
                barangRusak,
                peminjaman.getPeminjam(),
                tanggalPengembalian,
                kondisiBarang // Jenis kerusakan
            );
            pengembalian.setDendaKerusakanHilang(dendaRusakHilang);
            System.out.println("Barang " + barangRusak.getNamaBarang() + " " + kondisiBarang + ". Peminjam harus mengganti sebesar Rp" + dendaRusakHilang.getNilaiPenggantian() + ".");
        }

        daftarPengembalian.add(pengembalian);
        System.out.println("Proses pengembalian selesai untuk ID Peminjaman: " + idPeminjaman);
        return pengembalian;
    }

    // READ All
    public ArrayList<PengembalianModel> getAllPengembalian() {
        return new ArrayList<>(daftarPengembalian);
    }

    // READ By ID
    public PengembalianModel getPengembalianById(String idPengembalian) {
        for (PengembalianModel pengembalian : daftarPengembalian) {
            if (pengembalian.getIdPengembalian().equals(idPengembalian)) {
                return pengembalian;
            }
        }
        return null;
    }

    // UPDATE (Biasanya tidak banyak update untuk pengembalian, mungkin hanya status denda)
    // Contoh: update status pembayaran denda kerusakan/keterlambatan yang terkait
    public boolean updateStatusDendaPengembalian(String idPengembalian, String idDenda) {
        PengembalianModel pengembalian = getPengembalianById(idPengembalian);
        if (pengembalian != null) {
            if (pengembalian.getDendaKeterlambatan() != null && pengembalian.getDendaKeterlambatan().getIdDenda().equals(idDenda)) {
                return dendaKeterlambatanService.updateStatusPembayaran(idDenda, true);
            } else if (pengembalian.getDendaKerusakanHilang() != null && pengembalian.getDendaKerusakanHilang().getIdDendaKerusakan().equals(idDenda)) {
                return dendaKerusakanHilangService.updateStatusPenggantian(idDenda, true);
            }
        }
        System.out.println("Denda dengan ID " + idDenda + " tidak ditemukan dalam pengembalian " + idPengembalian);
        return false;
    }


    // DELETE (Sangat jarang dilakukan untuk transaksi seperti pengembalian)
    public boolean hapusPengembalian(String idPengembalian) {
        Iterator<PengembalianModel> iterator = daftarPengembalian.iterator();
        while (iterator.hasNext()) {
            PengembalianModel pengembalian = iterator.next();
            if (pengembalian.getIdPengembalian().equals(idPengembalian)) {
                // Warning: Menghapus pengembalian bisa mengakibatkan inkonsistensi data.
                // Anda mungkin perlu mengembalikan status peminjaman dan stok barang.
                // Untuk contoh ini, saya tidak akan menambahkan logika "rollback" otomatis.
                iterator.remove();
                System.out.println("Pengembalian " + idPengembalian + " berhasil dihapus.");
                return true;
            }
        }
        System.out.println("Pengembalian dengan ID " + idPengembalian + " tidak ditemukan.");
        return false;
    }
}