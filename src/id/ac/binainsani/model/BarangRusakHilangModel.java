package id.ac.binainsani.model;

public class BarangRusakHilangModel {
    private String idDendaKerusakan;
    private BarangModel barang;
    private PenggunaModel peminjam;
    private String tanggalKejadian;
    private String jenisKerusakan;   // "Rusak" or "Hilang"
    private double nilaiPenggantian; // The replacement value (harga barang)
    private boolean sudahDiganti;

    public BarangRusakHilangModel(String idDendaKerusakan, BarangModel barang, PenggunaModel peminjam, String tanggalKejadian, String jenisKerusakan, double nilaiPenggantian, boolean sudahDiganti) {
        this.idDendaKerusakan = idDendaKerusakan;
        this.barang = barang;
        this.peminjam = peminjam;
        this.tanggalKejadian = tanggalKejadian;
        this.jenisKerusakan = jenisKerusakan;
        this.nilaiPenggantian = nilaiPenggantian;
        this.sudahDiganti = sudahDiganti;
    }

    // Getters
    public String getIdDendaKerusakan() { return idDendaKerusakan; }
    public BarangModel getBarang() { return barang; }
    public PenggunaModel getPeminjam() { return peminjam; }
    public String getTanggalKejadian() { return tanggalKejadian; }
    public String getJenisKerusakan() { return jenisKerusakan; }
    public double getNilaiPenggantian() { return nilaiPenggantian; }
    public boolean isSudahDiganti() { return sudahDiganti; }

    // Setters
    public void setIdDendaKerusakan(String idDendaKerusakan) { this.idDendaKerusakan = idDendaKerusakan; }
    public void setBarang(BarangModel barang) { this.barang = barang; }
    public void setPeminjam(PenggunaModel peminjam) { this.peminjam = peminjam; }
    public void setTanggalKejadian(String tanggalKejadian) { this.tanggalKejadian = tanggalKejadian; }
    public void setJenisKerusakan(String jenisKerusakan) { this.jenisKerusakan = jenisKerusakan; }
    public void setNilaiPenggantian(double nilaiPenggantian) { this.nilaiPenggantian = nilaiPenggantian; }
    public void setSudahDiganti(boolean sudahDiganti) { this.sudahDiganti = sudahDiganti; }

    @Override
    public String toString() {
        return "ID: " + idDendaKerusakan + ", Barang: " + barang.getNamaBarang() +
               ", Peminjam: " + peminjam.getNamaPengguna() + ", Jenis: " + jenisKerusakan +
               ", Nilai Ganti: " + nilaiPenggantian + ", Sudah Diganti: " + sudahDiganti;
    }
}