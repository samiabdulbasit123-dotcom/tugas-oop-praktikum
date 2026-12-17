// Superclass
class Kendaraan {
    public String model;

    public Kendaraan(String model) {
        this.model = model;
    }

    public void informasi() {
        System.out.println("Model Kendaraan: " + model);
    }
}

// Subclass 1: Mobil
class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Info Mobil ===");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

// Subclass 2: Pesawat
class Pesawat extends Kendaraan {
    public String nama;
    public String jenis;

    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Info Pesawat ===");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

// Subclass 3: KapalLaut
class KapalLaut extends Kendaraan {
    public String nama;
    public String jenis;

    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    public void informasi() {
        System.out.println("=== Info Kapal Laut ===");
        System.out.println("Model : " + model);
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
    }
}

// Kelas Main
public class Main {
    public static void main(String[] args) {
        Mobil mobil = new Mobil("Darat", "Civic Turbo", "Sedan");
        Pesawat pesawat = new Pesawat("Udara", "Boeing 737", "Komersial");
        KapalLaut kapal = new KapalLaut("Laut", "KM Kelud", "Penumpang");

        mobil.informasi();
        System.out.println();
        pesawat.informasi();
        System.out.println();
        kapal.informasi();
    }
}