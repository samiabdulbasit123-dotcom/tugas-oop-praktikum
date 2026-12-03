import java.util.Scanner;

class Pangkat {
    double hitung(double basis, int eksponen) {
        double hasil = 1;
        for (int i = 1; i <= eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }
}

public class No2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pangkat p = new Pangkat();

        System.out.print("Masukkan bilangan pokok (basis) : ");
        double basis = input.nextDouble();
        System.out.print("Masukkan pangkat (eksponen)     : ");
        int eksponen = input.nextInt();

        System.out.println("Hasil pangkat = " + p.hitung(basis, eksponen));
        input.close();
    }
}