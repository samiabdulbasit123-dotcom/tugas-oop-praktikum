class PersegiPanjang {
    int panjang;
    int lebar;

    public PersegiPanjang(int panjang, int lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    int hitungLuas() {
        return panjang * lebar;
    }
}

class HitungBidang {
    // Method menerima dua objek PersegiPanjang sebagai parameter
    int hitungLuasHitam(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }
}

public class No5 {
    public static void main(String[] args) {
        PersegiPanjang bidangLuar = new PersegiPanjang(10, 5);
        PersegiPanjang bidangDalam = new PersegiPanjang(8, 4);

        HitungBidang hb = new HitungBidang();
        int luasHitam = hb.hitungLuasHitam(bidangLuar, bidangDalam);

        System.out.println("Luas bidang luar   : " + bidangLuar.hitungLuas());
        System.out.println("Luas bidang dalam  : " + bidangDalam.hitungLuas());
        System.out.println("Luas bidang hitam  : " + luasHitam);
    }
}