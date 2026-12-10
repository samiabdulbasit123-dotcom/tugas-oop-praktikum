class Hewan {
    String nama;

    void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends Hewan {
    public Kucing(String nama) {
        this.nama = nama;
    }

    String display() {
        return nama;
    }
}

public class No4 {
    public static void main(String[] args) {
        Kucing kucing = new Kucing("Mochi");
        System.out.println("Nama Hewan: " + kucing.display());
        kucing.makan();
    }
} 
    

