package id.ac.binainsani.service;

import id.ac.binainsani.model.DendaModel;
import id.ac.binainsani.model.PeminjamanModel;
import java.util.ArrayList;
import java.util.Iterator;

public class DendaService {
    private ArrayList<DendaModel> daftarDenda;
    private int nextId = 1;

    public DendaService() {
        this.daftarDenda = new ArrayList<>();
    }

    // CREATE
    public DendaModel tambahDenda(PeminjamanModel peminjaman, String jenisDenda, double jumlahDenda) {
        String idDenda = "DND-" + String.format("%03d", nextId++);
        DendaModel denda = new DendaModel(idDenda, peminjaman, jenisDenda, jumlahDenda);
        daftarDenda.add(denda);
        System.out.println("Denda " + jenisDenda + " sebesar Rp" + jumlahDenda + " berhasil dicatat.");
        return denda;
    }

    // READ All
    public ArrayList<DendaModel> getAllDenda() {
        return new ArrayList<>(daftarDenda);
    }

    // READ By ID
    public DendaModel getDendaById(String idDenda) {
        for (DendaModel denda : daftarDenda) {
            if (denda.getIdDenda().equals(idDenda)) {
                return denda;
            }
        }
        return null;
    }

    // READ By Peminjaman
    public DendaModel getDendaByPeminjaman(String idPeminjaman) {
        for (DendaModel denda : daftarDenda) {
            if (denda.getPeminjaman().getIdPeminjaman().equals(idPeminjaman)) {
                return denda;
            }
        }
        return null;
    }

    // UPDATE (Update status pembayaran)
    public boolean updateStatusPembayaran(String idDenda, boolean status) {
        DendaModel denda = getDendaById(idDenda);
        if (denda != null) {
            denda.setSudahDibayar(status);
            System.out.println("Status pembayaran denda " + idDenda + " berhasil diperbarui menjadi: " + status);
            return true;
        }
        System.out.println("Denda dengan ID " + idDenda + " tidak ditemukan.");
        return false;
    }

    // DELETE (Jika diperlukan, hati-hati menghapus data transaksi)
    public boolean hapusDenda(String idDenda) {
        Iterator<DendaModel> iterator = daftarDenda.iterator();
        while (iterator.hasNext()) {
            DendaModel denda = iterator.next();
            if (denda.getIdDenda().equals(idDenda)) {
                iterator.remove();
                System.out.println("Denda " + idDenda + " berhasil dihapus.");
                return true;
            }
        }
        System.out.println("Denda dengan ID " + idDenda + " tidak ditemukan.");
        return false;
    }
}