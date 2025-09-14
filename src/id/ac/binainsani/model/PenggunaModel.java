package id.ac.binainsani.model;

public class PenggunaModel {
    private String idPengguna;
    private String namaPengguna;
    private String alamat;
    private String noTelepon;
    private String role; // contoh: "Mahasiswa", "Dosen", "Staff"

    // Constructor
    public PenggunaModel(String idPengguna, String namaPengguna, String alamat, String noTelepon, String role) {
        this.idPengguna = idPengguna;
        this.namaPengguna = namaPengguna;
        this.alamat = alamat;
        this.noTelepon = noTelepon;
        this.role = role;
    }

    // Getters
    public String getIdPengguna() {
        return idPengguna;
    }

    public String getNamaPengguna() {
        return namaPengguna;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public String getRole() {
        return role;
    }

    // Setters
    public void setIdPengguna(String idPengguna) {
        this.idPengguna = idPengguna;
    }

    public void setNamaPengguna(String namaPengguna) {
        this.namaPengguna = namaPengguna;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "ID: " + idPengguna + ", Nama: " + namaPengguna + ", Role: " + role;
    }
}