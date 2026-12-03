class DeretGeometri {
    // Menerima referensi array sebagai parameter dan mengisi nilainya secara langsung
    void isiBarisan(int[] arr) {
        int nilaiAwal = 6;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = nilaiAwal;
            nilaiAwal *= 2; // dikali 2 setiap langkah: 6, 12, 24, 48, 96
        }
    }
}

public class No7 {
    public static void main(String[] args) {
        // Array kosong berkapasitas 5 elemen
        int[] barisan = new int[5];

        DeretGeometri dg = new DeretGeometri();
        
        // Mengirim referensi objek array 'barisan' ke method
        dg.isiBarisan(barisan);

        // Menampilkan isi array yang sudah berubah karena pass-by-reference
        System.out.print("Barisan angka: {");
        for (int i = 0; i < barisan.length; i++) {
            System.out.print(barisan[i]);
            if (i < barisan.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}
