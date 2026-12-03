class Kasir {
    double hargaBarang;
    int jumlahBarang;
    double diskon;
    double totalHarga;

    // Constructor 1: Hanya harga barang
    public Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
        this.totalHarga = hargaBarang;
    }

    // Constructor 2: Harga barang dan jumlah barang
    public Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
        this.totalHarga = hargaBarang * jumlahBarang;
    }

    // Constructor 3: Data lengkap (harga, jumlah, dan diskon dalam persen)
    public Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
        double subtotal = hargaBarang * jumlahBarang;
        this.totalHarga = subtotal - (subtotal * (diskon / 100));
    }

    void tampilkanStruk() {
        System.out.println("Harga Satuan : Rp " + hargaBarang);
        System.out.println("Jumlah       : " + jumlahBarang);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Total Bayar  : Rp " + totalHarga);
        System.out.println("-----------------------------------");
    }
}

public class No4 {
    public static void main(String[] args) {
        Kasir k1 = new Kasir(15000);
        Kasir k2 = new Kasir(15000, 3);
        Kasir k3 = new Kasir(15000, 3, 10); // diskon 10%

        System.out.println("=== Transaksi 1 (Hanya Harga) ===");
        k1.tampilkanStruk();

        System.out.println("=== Transaksi 2 (Harga + Jumlah) ===");
        k2.tampilkanStruk();

        System.out.println("=== Transaksi 3 (Lengkap + Diskon) ===");
        k3.tampilkanStruk();
    }
}