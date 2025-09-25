package Perpustakaan;

public class DemoPerpustakaan {
    public static void main(String[] args) {
        Buku b1 = new Buku("B001", "Laskar Pelangi", "Andrea Hirata");
        Buku b2 = new Buku("B002", "Perahu Kertas", "Dewi Lestari");

        Anggota a1 = new Anggota("A001", "Neyza Ratu");

        a1.pinjamBuku(b1);
        a1.pinjamBuku(b2);

        a1.tampilkanInfo();
    }
}