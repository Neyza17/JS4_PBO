package Perpustakaan;

import java.util.ArrayList;

public class Anggota {
    private String idAnggota;
    private String nama;
    private ArrayList<Peminjaman> daftarPeminjaman;

    public Anggota(String idAnggota, String nama) {
        this.idAnggota = idAnggota;
        this.nama = nama;
        this.daftarPeminjaman = new ArrayList<>();
    }

    public void pinjamBuku(Buku buku) {
        Peminjaman peminjaman = new Peminjaman("PM-" + (daftarPeminjaman.size()+1), this);
        peminjaman.tambahBuku(buku);
        daftarPeminjaman.add(peminjaman);
    }

    public void kembalikanBuku(Peminjaman peminjaman) {
        daftarPeminjaman.remove(peminjaman);
        for (Buku buku : peminjaman.getDaftarBuku()) {
            buku.ubahStatus(false); 
        }
    }

    public void tampilkanInfo() {
        System.out.println("ID Anggota : " + idAnggota);
        System.out.println("Nama       : " + nama);
        System.out.println("Daftar Peminjaman: ");
        if (daftarPeminjaman.isEmpty()) {
            System.out.println("\tBelum ada peminjaman.");
        } else {
            for (Peminjaman p : daftarPeminjaman) {
                p.tampilkanInfo();
            }
        }
    }
}