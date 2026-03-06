import java.util.ArrayList;

public class Buku {
    String judul;
    ArrayList<String> penulis;
    String sinopsis;

    public Buku(String judul, String sinopsis) {
        this.judul = judul;
        this.sinopsis = sinopsis;
        penulis = new ArrayList<>();
    }

    public void tambahPenulis(String namaPenulis) {
        penulis.add(namaPenulis);
    }

    public void tampilkanBuku() {
        System.out.println("Judul Buku : " + judul);
        System.out.println("Penulis : " + penulis);
        System.out.println("Sinopsis : " + sinopsis);
        System.out.println("Jumlah kata sinopsis : " + hitungJumlahKata());
    }

    public int hitungJumlahKata() {
        String[] kata = sinopsis.split(" ");
        return kata.length;
    }

    public int cekKesamaan(Buku bukuLain) {

        int sama = 0;
        int total = 3;

        if(this.judul.equals(bukuLain.judul)){
            sama++;
        }

        if(this.sinopsis.equals(bukuLain.sinopsis)){
            sama++;
        }

        if(this.penulis.equals(bukuLain.penulis)){
            sama++;
        }

        return (sama * 100) / total;
    }

    public Buku copy(){
        Buku bukuBaru = new Buku(this.judul, this.sinopsis);
        bukuBaru.penulis = new ArrayList<>(this.penulis);
        return bukuBaru;
    }
}