package id.ac.binainsani.service;

import id.ac.binainsani.model.PeminjamanModel;
import id.ac.binainsani.model.BarangModel;
import id.ac.binainsani.model.PenggunaModel;
import id.ac.binainsani.service.BarangService; // Dependency
import java.util.ArrayList;
import java.util.Iterator;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class PeminjamanService {
    private ArrayList<PeminjamanModel> daftarPeminjaman;
    private BarangService barangService; // Untuk mengelola stok barang
    private int nextId = 1;

    public PeminjamanService(BarangService barangService) {
        this.daftarPeminjaman = new ArrayList<>();
        this.barangService = barangService;
    }

    // CREATE
    public PeminjamanModel pinjamBarang(BarangModel barang, PenggunaModel peminjam, String tanggalPeminjaman, String tanggalJatuhTempo) {
        if (barang == null || peminjam == null) {
            System.out.println("Barang atau Peminjam tidak valid.");
            return null;
        }
        if (barang.getStok() <= 0) {
            System.out.println("Stok barang " + barang.getNamaBarang() + " tidak tersedia.");
            return null;
        }

        String idPeminjaman = "PJM-" + String.format("%03d", nextId++);
        PeminjamanModel peminjaman = new PeminjamanModel(idPeminjaman, barang, peminjam, tanggalPeminjaman, tanggalJatuhTempo);
        daftarPeminjaman.add(peminjaman);
        barangService.kurangiStok(barang, 1); // Kurangi stok barang
        System.out.println("Peminjaman berhasil dicatat: " + peminjaman.getIdPeminjaman());
        return peminjaman;
    }

    // READ All
    public ArrayList<PeminjamanModel> getAllPeminjaman() {
        return new ArrayList<>(daftarPeminjaman);
    }

    // READ By ID
    public PeminjamanModel getPeminjamanById(String idPeminjaman) {
        for (PeminjamanModel peminjaman : daftarPeminjaman) {
            if (peminjaman.getIdPeminjaman().equals(idPeminjaman)) {
                return peminjaman;
            }
        }
        return null;
    }

    // READ Peminjaman yang Belum Dikembalikan
    public ArrayList<PeminjamanModel> getPeminjamanBelumDikembalikan() {
        ArrayList<PeminjamanModel> result = new ArrayList<>();
        for (PeminjamanModel peminjaman : daftarPeminjaman) {
            if (!peminjaman.isSudahDikembalikan()) {
                result.add(peminjaman);
            }
        }
        return result;
    }

    // UPDATE (Menandai sudah dikembalikan)
    public boolean markAsReturned(String idPeminjaman) {
        PeminjamanModel peminjaman = getPeminjamanById(idPeminjaman);
        if (peminjaman != null) {
            peminjaman.setSudahDikembalikan(true);
            System.out.println("Peminjaman " + idPeminjaman + " ditandai sudah dikembalikan.");
            return true;
        }
        System.out.println("Peminjaman dengan ID " + idPeminjaman + " tidak ditemukan.");
        return false;
    }

    // DELETE (Hanya jika benar-benar diperlukan, biasanya tidak disarankan untuk transaksi)
    public boolean hapusPeminjaman(String idPeminjaman) {
        Iterator<PeminjamanModel> iterator = daftarPeminjaman.iterator();
        while (iterator.hasNext()) {
            PeminjamanModel peminjaman = iterator.next();
            if (peminjaman.getIdPeminjaman().equals(idPeminjaman)) {
                if (!peminjaman.isSudahDikembalikan()) {
                    barangService.tambahStok(peminjaman.getBarang(), 1); // Kembalikan stok jika belum dikembalikan
                }
                iterator.remove();
                System.out.println("Peminjaman " + idPeminjaman + " berhasil dihapus.");
                return true;
            }
        }
        System.out.println("Peminjaman dengan ID " + idPeminjaman + " tidak ditemukan.");
        return false;
    }

    // Metode untuk menghitung keterlambatan (bisa dipindahkan ke DendaService atau Util)
    public long hitungKeterlambatanHari(String tanggalJatuhTempo, String tanggalPengembalian) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate jatuhTempo = LocalDate.parse(tanggalJatuhTempo, formatter);
        LocalDate kembali = LocalDate.parse(tanggalPengembalian, formatter);

        if (kembali.isAfter(jatuhTempo)) {
            return ChronoUnit.DAYS.between(jatuhTempo, kembali);
        }
        return 0; // Tidak terlambat
    }
}