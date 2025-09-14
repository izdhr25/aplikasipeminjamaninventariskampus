package id.ac.binainsani.model;

public class BarangModel {
    private String idBarang;
    private String namaBarang;
    private String jenisBarang;
    private double hargaBarang; // Penting untuk denda rusak/hilang
    private int stok;
    private boolean tersedia; // Status ketersediaan

    // Constructor
    public BarangModel(String idBarang, String namaBarang, String jenisBarang, double hargaBarang, int stok) {
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        this.jenisBarang = jenisBarang;
        this.hargaBarang = hargaBarang;
        this.stok = stok;
        this.tersedia = (stok > 0); // Tersedia jika stok > 0
    }

    // Getters
    public String getIdBarang() {
        return idBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public String getJenisBarang() {
        return jenisBarang;
    }

    public double getHargaBarang() {
        return hargaBarang;
    }

    public int getStok() {
        return stok;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    // Setters (untuk update)
    public void setIdBarang(String idBarang) {
        this.idBarang = idBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public void setJenisBarang(String jenisBarang) {
        this.jenisBarang = jenisBarang;
    }

    public void setHargaBarang(double hargaBarang) {
        this.hargaBarang = hargaBarang;
    }

    public void setStok(int stok) {
        this.stok = stok;
        this.tersedia = (stok > 0);
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    @Override
    public String toString() {
        return "ID: " + idBarang + ", Nama: " + namaBarang + ", Jenis: " + jenisBarang +
               ", Harga: " + hargaBarang + ", Stok: " + stok + ", Tersedia: " + tersedia;
    }
}