class Produk {
    String judul;
    String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + "\nPenulis: " + penulis;
    }
}

class Komik extends Produk {
    int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "=== Info Komik ===\n" + super.getInfoProduk() + "\nJumlah Halaman: " + jumlahHalaman + " halaman";
    }
}

class Games extends Produk {
    int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "=== Info Games ===\n" + super.getInfoProduk() + "\nWaktu Main: " + waktuMain + " jam";
    }
}

public class No3 {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "One Piece", "Eiichiro Oda");
        Games game = new Games(120, "The Witcher 3", "CD Projekt Red");

        System.out.println(komik.getInfoProduk());
        System.out.println();
        System.out.println(game.getInfoProduk());
    }
}