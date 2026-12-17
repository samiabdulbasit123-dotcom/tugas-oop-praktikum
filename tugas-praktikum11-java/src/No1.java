class Bentuk {
    public double luas() {
        return 0;
    }
}

class PersegiPanjang extends Bentuk {
    double panjang, lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        return panjang * lebar;
    }
}

class BujurSangkar extends Bentuk {
    double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        return sisi * sisi;
    }
}

class Segitiga extends Bentuk {
    double alas, tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

class Lingkaran extends Bentuk {
    double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    @Override
    public double luas() {
        return Math.PI * jariJari * jariJari;
    }
}

public class No1 {
    public static void main(String[] args) {
        Bentuk pp = new PersegiPanjang(10, 5);
        Bentuk bs = new BujurSangkar(6);
        Bentuk s = new Segitiga(8, 4);
        Bentuk l = new Lingkaran(7);

        System.out.println("Luas Persegi Panjang : " + pp.luas());
        System.out.println("Luas Bujur Sangkar   : " + bs.luas());
        System.out.println("Luas Segitiga        : " + s.luas());
        System.out.println("Luas Lingkaran       : " + l.luas());
    }
}