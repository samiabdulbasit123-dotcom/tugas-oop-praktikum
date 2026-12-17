class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // Setter dan Getter untuk judul
    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    // Setter dan Getter untuk penulis
    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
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
        return "=== Info Komik ===\nJudul: " + getJudul() + "\nPenulis: " + getPenulis() + "\nJumlah Halaman: " + jumlahHalaman + " halaman";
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
        return "=== Info Games ===\nJudul: " + getJudul() + "\nPenulis: " + getPenulis() + "\nWaktu Main: " + waktuMain + " jam";
    }
}

public class No5 {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "One Piece", "Eiichiro Oda");
        Games game = new Games(120, "The Witcher 3", "CD Projekt Red");

        // Contoh penggunaan setter untuk mengubah nilai
        komik.setJudul("One Piece: Wano Arc");

        System.out.println(komik.getInfoProduk());
        System.out.println();
        System.out.println(game.getInfoProduk());
    }
}
