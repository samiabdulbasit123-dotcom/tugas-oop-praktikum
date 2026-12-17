interface DataUniversitas {
    void tampilkanData();
}

class UniversitasCianjur implements DataUniversitas {
    String namaUniversitas = "Universitas Suryakancana";
    String alamat = "Pasir Gede";
    String telepon = "08123-3210-3123";
    String provinsi = "Jawa Barat";
    String negara = "Indonesia";

    @Override
    public void tampilkanData() {
        System.out.println("Data Universitas Cianjur");
        System.out.println("------------------------------------------");
        System.out.printf("%-18s : %s\n", "Nama Universitas", namaUniversitas);
        System.out.printf("%-18s : %s\n", "Alamat", alamat);
        System.out.printf("%-18s : %s\n", "Telepon", telepon);
        System.out.printf("%-18s : %s\n", "Provinsi", provinsi);
        System.out.printf("%-18s : %s\n", "Negara", negara);
    }
}

public class No2 {
    public static void main(String[] args) {
        DataUniversitas univ = new UniversitasCianjur();
        univ.tampilkanData();
    }
}