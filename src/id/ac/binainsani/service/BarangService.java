package id.ac.binainsani.service;

import id.ac.binainsani.model.BarangModel;
import java.util.ArrayList;
import java.util.Iterator;

public class BarangService {
    private ArrayList<BarangModel> daftarBarang;
    private int nextId = 1; // Untuk idBarang otomatis

    public BarangService() {
        this.daftarBarang = new ArrayList<>();
    }

    // CREATE
    public void tambahBarang(String namaBarang, String jenisBarang, double hargaBarang, int stok) {
        String idBarang = "BRG-" + String.format("%03d", nextId++);
        BarangModel barang = new BarangModel(idBarang, namaBarang, jenisBarang, hargaBarang, stok);
        daftarBarang.add(barang);
        System.out.println("Barang berhasil ditambahkan: " + barang.getNamaBarang());
    }

    // CREATE (Overload jika ingin langsung menambahkan objek BarangModel)
    public void tambahBarang(BarangModel barang) {
        if (!daftarBarang.contains(barang)) { // Hindari duplikasi jika id sudah ada
            daftarBarang.add(barang);
            System.out.println("Barang berhasil ditambahkan: " + barang.getNamaBarang());
        } else {
            System.out.println("Barang dengan ID " + barang.getIdBarang() + " sudah ada.");
        }
    }

    // READ All
    public ArrayList<BarangModel> getAllBarang() {
        return new ArrayList<>(daftarBarang); // Return a copy
    }

    // READ By ID
    public BarangModel getBarangById(String idBarang) {
        for (BarangModel barang : daftarBarang) {
            if (barang.getIdBarang().equals(idBarang)) {
                return barang;
            }
        }
        return null; // Not found
    }

    // UPDATE
    public boolean updateBarang(String idBarang, String namaBarang, String jenisBarang, double hargaBarang, int stok) {
        BarangModel barang = getBarangById(idBarang);
        if (barang != null) {
            barang.setNamaBarang(namaBarang);
            barang.setJenisBarang(jenisBarang);
            barang.setHargaBarang(hargaBarang);
            barang.setStok(stok);
            System.out.println("Barang " + idBarang + " berhasil diperbarui.");
            return true;
        }
        System.out.println("Barang dengan ID " + idBarang + " tidak ditemukan.");
        return false;
    }

    // DELETE
    public boolean hapusBarang(String idBarang) {
        Iterator<BarangModel> iterator = daftarBarang.iterator();
        while (iterator.hasNext()) {
            BarangModel barang = iterator.next();
            if (barang.getIdBarang().equals(idBarang)) {
                iterator.remove();
                System.out.println("Barang " + idBarang + " berhasil dihapus.");
                return true;
            }
        }
        System.out.println("Barang dengan ID " + idBarang + " tidak ditemukan.");
        return false;
    }

    // Metode untuk mengupdate stok saat peminjaman/pengembalian
    public void kurangiStok(BarangModel barang, int jumlah) {
        if (barang != null && barang.getStok() >= jumlah) {
            barang.setStok(barang.getStok() - jumlah);
            System.out.println("Stok barang " + barang.getNamaBarang() + " berkurang menjadi " + barang.getStok());
        } else if (barang != null) {
            System.out.println("Stok " + barang.getNamaBarang() + " tidak cukup.");
        }
    }

    public void tambahStok(BarangModel barang, int jumlah) {
        if (barang != null) {
            barang.setStok(barang.getStok() + jumlah);
            System.out.println("Stok barang " + barang.getNamaBarang() + " bertambah menjadi " + barang.getStok());
        }
    }
}