class Produk {
    String judul;
    String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    String getInfoDasar() {
        return judul + " | Penulis: " + penulis;
    }
}

class Komik extends Produk {
    int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    void getInfoProduk() {
        System.out.println("=== Info Komik ===");
        System.out.println("Judul          : " + judul);
        System.out.println("Penulis        : " + penulis);
        System.out.println("Jumlah Halaman : " + jumlahHalaman + " halaman");
    }
}

class Games extends Produk {
    int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    void getInfoProduk() {
        System.out.println("=== Info Games ===");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Waktu Main  : " + waktuMain + " jam");
    }
}

public class No6 {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "One Piece", "Eiichiro Oda");
        Games game = new Games(120, "The Witcher 3", "CD Projekt Red");

        komik.getInfoProduk();
        System.out.println();
        game.getInfoProduk();
    }
}