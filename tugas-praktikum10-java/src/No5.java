class Produk {
    String judul;
    String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    void getInfoProduk() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}

class Komik extends Produk {
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    void getInfoProduk() {
        System.out.println("=== Info Komik ===");
        super.getInfoProduk();
    }
}

class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    @Override
    void getInfoProduk() {
        System.out.println("=== Info Games ===");
        super.getInfoProduk();
    }
}

public class No5 {
    public static void main(String[] args) {
        Komik komik = new Komik("Naruto", "Masashi Kishimoto");
        Games game = new Games("Elden Ring", "Hidetaka Miyazaki");

        komik.getInfoProduk();
        System.out.println();
        game.getInfoProduk();
    }
}