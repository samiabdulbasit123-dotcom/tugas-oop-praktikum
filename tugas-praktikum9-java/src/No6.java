class HasilRataRata {
    double total;
    double rataRata;

    public HasilRataRata(double total, double rataRata) {
        this.total = total;
        this.rataRata = rataRata;
    }
}

class KalkulatorData {
    double[] data;

    // Mengirimkan sejumlah nilai melalui constructor (menggunakan varargs / array)
    public KalkulatorData(double... data) {
        this.data = data;
    }

    // Mengembalikan objek bertipe HasilRataRata sebagai nilai kembali (return object)
    HasilRataRata prosesHitung() {
        double total = 0;
        for (double nilai : data) {
            total += nilai;
        }
        double rata = (data.length > 0) ? (total / data.length) : 0;
        
        return new HasilRataRata(total, rata);
    }
}

public class No6 {
    public static void main(String[] args) {
        // Mengirim nilai-nilai lewat constructor
        KalkulatorData kd = new KalkulatorData(80, 90, 75, 85, 100);

        // Menerima objek sebagai nilai kembali
        HasilRataRata hasil = kd.prosesHitung();

        System.out.println("Total Nilai : " + hasil.total);
        System.out.println("Rata-rata   : " + hasil.rataRata);
    }
}