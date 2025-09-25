package Perpustakaan;

import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Peminjaman {
    private String idPeminjaman;
    private Anggota anggota;
    private ArrayList<Buku> daftarBuku;
    private LocalDate tanggalPinjam;
    private LocalDate tanggalKembali;

    public Peminjaman(String idPeminjaman, Anggota anggota) {
        this.idPeminjaman = idPeminjaman;
        this.anggota = anggota;
        this.daftarBuku = new ArrayList<>();
        this.tanggalPinjam = LocalDate.now(); 
        this.tanggalKembali = null;           
    }

    public void tambahBuku(Buku buku) {
        if (!buku.isDipinjam()) {
            daftarBuku.add(buku);
            buku.ubahStatus(true);
        } else {
            System.out.println("Buku sudah dipinjam, tidak bisa ditambahkan lagi.");
        }
    }

    public void hapusBuku(Buku buku) {
        daftarBuku.remove(buku);
        buku.ubahStatus(false);
    }

    public void tampilkanInfo() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.println("ID Peminjaman : " + idPeminjaman);
        System.out.println("Tanggal Pinjam: " + tanggalPinjam.format(fmt));
        if (tanggalKembali != null){
            System.out.println("Tanggal Kembali: " + tanggalKembali.format(fmt));
        }
        System.out.println("Daftar Buku: ");
        for (Buku b : daftarBuku) {
            b.tampilkanInfo();
        }
        System.out.println("----------------------");
    }

    public ArrayList<Buku> getDaftarBuku() {
        return daftarBuku;
    }

    public void setTanggalKembali(LocalDate tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }
}