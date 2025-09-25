package Perpustakaan;

public class Buku {
    private String idBuku;
    private String judul;
    private String penulis;
    private boolean statusDipinjam;

    public Buku(String idBuku, String judul, String penulis) {
        this.idBuku = idBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.statusDipinjam = false;
    }

    public void tampilkanInfo() {
        System.out.println("ID Buku : " + idBuku + ", Judul : " + judul +
                ", Penulis : " + penulis + ", Dipinjam : " + statusDipinjam);
    }

    public void ubahStatus(boolean dipinjam) {
        this.statusDipinjam = dipinjam;
    }

    public boolean isDipinjam() {
        return statusDipinjam;
    }
}