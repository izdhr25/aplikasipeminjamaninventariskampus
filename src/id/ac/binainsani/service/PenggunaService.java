package id.ac.binainsani.service;

import id.ac.binainsani.model.PenggunaModel;
import java.util.ArrayList;
import java.util.Iterator;

public class PenggunaService {
    private ArrayList<PenggunaModel> daftarPengguna;
    private int nextId = 1; // Untuk idPengguna otomatis

    public PenggunaService() {
        this.daftarPengguna = new ArrayList<>();
    }

    // CREATE
    public void tambahPengguna(String namaPengguna, String alamat, String noTelepon, String role) {
        String idPengguna = "PGN-" + String.format("%03d", nextId++);
        PenggunaModel pengguna = new PenggunaModel(idPengguna, namaPengguna, alamat, noTelepon, role);
        daftarPengguna.add(pengguna);
        System.out.println("Pengguna berhasil ditambahkan: " + pengguna.getNamaPengguna());
    }

    // CREATE (Overload jika ingin langsung menambahkan objek PenggunaModel)
    public void tambahPengguna(PenggunaModel pengguna) {
        if (!daftarPengguna.contains(pengguna)) {
            daftarPengguna.add(pengguna);
            System.out.println("Pengguna berhasil ditambahkan: " + pengguna.getNamaPengguna());
        } else {
            System.out.println("Pengguna dengan ID " + pengguna.getIdPengguna() + " sudah ada.");
        }
    }

    // READ All
    public ArrayList<PenggunaModel> getAllPengguna() {
        return new ArrayList<>(daftarPengguna);
    }

    // READ By ID
    public PenggunaModel getPenggunaById(String idPengguna) {
        for (PenggunaModel pengguna : daftarPengguna) {
            if (pengguna.getIdPengguna().equals(idPengguna)) {
                return pengguna;
            }
        }
        return null;
    }

    // UPDATE
    public boolean updatePengguna(String idPengguna, String namaPengguna, String alamat, String noTelepon, String role) {
        PenggunaModel pengguna = getPenggunaById(idPengguna);
        if (pengguna != null) {
            pengguna.setNamaPengguna(namaPengguna);
            pengguna.setAlamat(alamat);
            pengguna.setNoTelepon(noTelepon);
            pengguna.setRole(role);
            System.out.println("Pengguna " + idPengguna + " berhasil diperbarui.");
            return true;
        }
        System.out.println("Pengguna dengan ID " + idPengguna + " tidak ditemukan.");
        return false;
    }

    // DELETE
    public boolean hapusPengguna(String idPengguna) {
        Iterator<PenggunaModel> iterator = daftarPengguna.iterator();
        while (iterator.hasNext()) {
            PenggunaModel pengguna = iterator.next();
            if (pengguna.getIdPengguna().equals(idPengguna)) {
                iterator.remove();
                System.out.println("Pengguna " + idPengguna + " berhasil dihapus.");
                return true;
            }
        }
        System.out.println("Pengguna dengan ID " + idPengguna + " tidak ditemukan.");
        return false;
    }
}