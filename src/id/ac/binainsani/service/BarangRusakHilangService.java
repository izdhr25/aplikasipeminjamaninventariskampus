package id.ac.binainsani.service;

import id.ac.binainsani.model.BarangRusakHilangModel;
import id.ac.binainsani.model.BarangModel;
import id.ac.binainsani.model.PenggunaModel;
import java.util.ArrayList;
import java.util.Iterator;

public class BarangRusakHilangService {
    private ArrayList<BarangRusakHilangModel> daftarDendaKerusakan;
    private int nextId = 1;

    public BarangRusakHilangService() {
        this.daftarDendaKerusakan = new ArrayList<>();
    }

    // CREATE
    public BarangRusakHilangModel tambahDendaKerusakan(BarangModel barang, PenggunaModel peminjam, String tanggalKejadian, String jenisKerusakan) {
        double nilaiPenggantian = barang.getHargaBarang();
        String idDenda = "DRH-" + String.format("%03d", nextId++);

        BarangRusakHilangModel denda = new BarangRusakHilangModel(
            idDenda, barang, peminjam, tanggalKejadian, jenisKerusakan, nilaiPenggantian, false
        );
        daftarDendaKerusakan.add(denda);
        System.out.println("Denda kerusakan/kehilangan berhasil ditambahkan: " + denda.getIdDendaKerusakan());
        return denda;
    }

    // READ All
    public ArrayList<BarangRusakHilangModel> getAllDendaKerusakan() {
        return new ArrayList<>(daftarDendaKerusakan);
    }

    // READ By ID
    public BarangRusakHilangModel getDendaKerusakanById(String idDenda) {
        for (BarangRusakHilangModel denda : daftarDendaKerusakan) {
            if (denda.getIdDendaKerusakan().equals(idDenda)) {
                return denda;
            }
        }
        return null;
    }

    // READ By Peminjam
    public ArrayList<BarangRusakHilangModel> getDendaKerusakanByPeminjam(String idPengguna) {
        ArrayList<BarangRusakHilangModel> result = new ArrayList<>();
        for (BarangRusakHilangModel denda : daftarDendaKerusakan) {
            if (denda.getPeminjam().getIdPengguna().equals(idPengguna)) {
                result.add(denda);
            }
        }
        return result;
    }

    // UPDATE (Mark as replaced/paid)
    public boolean updateStatusPenggantian(String idDenda, boolean status) {
        BarangRusakHilangModel denda = getDendaKerusakanById(idDenda);
        if (denda != null) {
            denda.setSudahDiganti(status);
            System.out.println("Status denda " + idDenda + " berhasil diperbarui menjadi: " + status);
            return true;
        }
        System.out.println("Denda dengan ID " + idDenda + " tidak ditemukan.");
        return false;
    }

    // DELETE
    public boolean hapusDendaKerusakan(String idDenda) {
        Iterator<BarangRusakHilangModel> iterator = daftarDendaKerusakan.iterator();
        while (iterator.hasNext()) {
            BarangRusakHilangModel denda = iterator.next();
            if (denda.getIdDendaKerusakan().equals(idDenda)) {
                iterator.remove();
                System.out.println("Denda dengan ID " + idDenda + " berhasil dihapus.");
                return true;
            }
        }
        System.out.println("Denda dengan ID " + idDenda + " tidak ditemukan.");
        return false;
    }
}