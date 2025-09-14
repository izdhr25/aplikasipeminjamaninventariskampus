package id.ac.binainsani.model;

public class PengembalianModel {
    private String idPengembalian;
    private PeminjamanModel peminjaman; // Referensi ke peminjaman yang relevan
    private String tanggalPengembalian; // YYYY-MM-DD
    private DendaModel dendaKeterlambatan; // Jika ada denda keterlambatan
    private BarangRusakHilangModel dendaKerusakanHilang; // Jika ada denda kerusakan/hilang
    private String kondisiBarangSaatKembali; // "Baik", "Rusak", "Hilang"

    // Constructor
    public PengembalianModel(String idPengembalian, PeminjamanModel peminjaman, String tanggalPengembalian, String kondisiBarangSaatKembali) {
        this.idPengembalian = idPengembalian;
        this.peminjaman = peminjaman;
        this.tanggalPengembalian = tanggalPengembalian;
        this.kondisiBarangSaatKembali = kondisiBarangSaatKembali;
        this.dendaKeterlambatan = null; // Default: tidak ada denda keterlambatan
        this.dendaKerusakanHilang = null; // Default: tidak ada denda kerusakan/hilang
    }

    // Getters
    public String getIdPengembalian() {
        return idPengembalian;
    }

    public PeminjamanModel getPeminjaman() {
        return peminjaman;
    }

    public String getTanggalPengembalian() {
        return tanggalPengembalian;
    }

    public DendaModel getDendaKeterlambatan() {
        return dendaKeterlambatan;
    }

    public BarangRusakHilangModel getDendaKerusakanHilang() {
        return dendaKerusakanHilang;
    }

    public String getKondisiBarangSaatKembali() {
        return kondisiBarangSaatKembali;
    }

    // Setters
    public void setIdPengembalian(String idPengembalian) {
        this.idPengembalian = idPengembalian;
    }

    public void setPeminjaman(PeminjamanModel peminjaman) {
        this.peminjaman = peminjaman;
    }

    public void setTanggalPengembalian(String tanggalPengembalian) {
        this.tanggalPengembalian = tanggalPengembalian;
    }

    public void setDendaKeterlambatan(DendaModel dendaKeterlambatan) {
        this.dendaKeterlambatan = dendaKeterlambatan;
    }

    public void setDendaKerusakanHilang(BarangRusakHilangModel dendaKerusakanHilang) {
        this.dendaKerusakanHilang = dendaKerusakanHilang;
    }

    public void setKondisiBarangSaatKembali(String kondisiBarangSaatKembali) {
        this.kondisiBarangSaatKembali = kondisiBarangSaatKembali;
    }

    @Override
    public String toString() {
        String infoDendaKeterlambatan = (dendaKeterlambatan != null) ? ", Denda Keterlambatan: " + dendaKeterlambatan.getJumlahDenda() : "";
        String infoDendaKerusakanHilang = (dendaKerusakanHilang != null) ? ", Denda Rusak/Hilang: " + dendaKerusakanHilang.getNilaiPenggantian() : "";

        return "ID Pengembalian: " + idPengembalian +
               ", ID Peminjaman: " + peminjaman.getIdPeminjaman() +
               ", Tgl Kembali: " + tanggalPengembalian +
               ", Kondisi: " + kondisiBarangSaatKembali +
               infoDendaKeterlambatan + infoDendaKerusakanHilang;
    }
}