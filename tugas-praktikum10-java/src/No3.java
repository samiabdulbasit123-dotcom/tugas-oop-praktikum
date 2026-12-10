class Kubus {
    private double sisi;

    // Setter public untuk mengisi nilai sisi yang bersifat private
    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    // Getter public untuk mengambil nilai sisi
    public double getSisi() {
        return sisi;
    }

    // Method public untuk menghitung volume kubus
    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class No3 {
    public static void main(String[] args) {
        Kubus k = new Kubus();
        k.setSisi(5);

        System.out.println("Panjang Sisi : " + k.getSisi());
        System.out.println("Volume Kubus : " + k.hitungVolume());
    }
}