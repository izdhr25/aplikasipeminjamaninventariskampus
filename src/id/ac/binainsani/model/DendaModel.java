package id.ac.binainsani.model;

public class DendaModel {
    private String idDenda;
    private PeminjamanModel peminjaman; // Peminjaman yang menyebabkan denda
    private String jenisDenda; // Contoh: "Keterlambatan"
    private double jumlahDenda;
    private boolean sudahDibayar;

    public DendaModel(String idDenda, PeminjamanModel peminjaman, String jenisDenda, double jumlahDenda) {
        this.idDenda = idDenda;
        this.peminjaman = peminjaman;
        this.jenisDenda = jenisDenda;
        this.jumlahDenda = jumlahDenda;
        this.sudahDibayar = false;
    }

    // Getters
    public String getIdDenda() {
        return idDenda;
    }

    public PeminjamanModel getPeminjaman() {
        return peminjaman;
    }

    public String getJenisDenda() {
        return jenisDenda;
    }

    public double getJumlahDenda() {
        return jumlahDenda;
    }

    public boolean isSudahDibayar() {
        return sudahDibayar;
    }

    // Setters
    public void setIdDenda(String idDenda) {
        this.idDenda = idDenda;
    }

    public void setPeminjaman(PeminjamanModel peminjaman) {
        this.peminjaman = peminjaman;
    }

    public void setJenisDenda(String jenisDenda) {
        this.jenisDenda = jenisDenda;
    }

    public void setJumlahDenda(double jumlahDenda) {
        this.jumlahDenda = jumlahDenda;
    }

    public void setSudahDibayar(boolean sudahDibayar) {
        this.sudahDibayar = sudahDibayar;
    }

    @Override
    public String toString() {
        return "ID Denda: " + idDenda + ", ID Peminjaman: " + peminjaman.getIdPeminjaman() +
               ", Jenis: " + jenisDenda + ", Jumlah: " + jumlahDenda +
               ", Status Bayar: " + (sudahDibayar ? "Sudah" : "Belum");
    }
}