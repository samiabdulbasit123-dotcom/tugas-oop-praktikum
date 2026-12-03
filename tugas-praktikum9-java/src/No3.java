import java.util.Scanner;

class KonversiBiner {
    String keBiner(int desimal) {
        if (desimal == 0) return "0";
        String biner = "";
        while (desimal > 0) {
            int sisa = desimal % 2;
            biner = sisa + biner;
            desimal /= 2;
        }
        return biner;
    }
}

public class No3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        KonversiBiner kb = new KonversiBiner();

        System.out.print("Masukkan bilangan bulat (desimal): ");
        int angka = input.nextInt();

        System.out.println("Bentuk biner = " + kb.keBiner(angka));
        input.close();
    }
}