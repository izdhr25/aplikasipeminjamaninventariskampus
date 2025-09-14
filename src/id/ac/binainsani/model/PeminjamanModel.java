package id.ac.binainsani.model;

public class PeminjamanModel {
    private String idPeminjaman;
    private BarangModel barang;
    private PenggunaModel peminjam;
    private String tanggalPeminjaman; // YYYY-MM-DD
    private String tanggalJatuhTempo; // YYYY-MM-DD
    private boolean sudahDikembalikan;

    // Constructor
    public PeminjamanModel(String idPeminjaman, BarangModel barang, PenggunaModel peminjam, String tanggalPeminjaman, String tanggalJatuhTempo) {
        this.idPeminjaman = idPeminjaman;
        this.barang = barang;
        this.peminjam = peminjam;
        this.tanggalPeminjaman = tanggalPeminjaman;
        this.tanggalJatuhTempo = tanggalJatuhTempo;
        this.sudahDikembalikan = false; // Default: belum dikembalikan
    }

    // Getters
    public String getIdPeminjaman() {
        return idPeminjaman;
    }

    public BarangModel getBarang() {
        return barang;
    }

    public PenggunaModel getPeminjam() {
        return peminjam;
    }

    public String getTanggalPeminjaman() {
        return tanggalPeminjaman;
    }

    public String getTanggalJatuhTempo() {
        return tanggalJatuhTempo;
    }

    public boolean isSudahDikembalikan() {
        return sudahDikembalikan;
    }

    // Setters
    public void setIdPeminjaman(String idPeminjaman) {
        this.idPeminjaman = idPeminjaman;
    }

    public void setBarang(BarangModel barang) {
        this.barang = barang;
    }

    public void setPeminjam(PenggunaModel peminjam) {
        this.peminjam = peminjam;
    }

    public void setTanggalPeminjaman(String tanggalPeminjaman) {
        this.tanggalPeminjaman = tanggalPeminjaman;
    }

    public void setTanggalJatuhTempo(String tanggalJatuhTempo) {
        this.tanggalJatuhTempo = tanggalJatuhTempo;
    }

    public void setSudahDikembalikan(boolean sudahDikembalikan) {
        this.sudahDikembalikan = sudahDikembalikan;
    }

    @Override
    public String toString() {
        return "ID Peminjaman: " + idPeminjaman +
               ", Barang: " + barang.getNamaBarang() +
               ", Peminjam: " + peminjam.getNamaPengguna() +
               ", Tgl Pinjam: " + tanggalPeminjaman +
               ", Tgl Tempo: " + tanggalJatuhTempo +
               ", Dikembalikan: " + (sudahDikembalikan ? "Sudah" : "Belum");
    }
}