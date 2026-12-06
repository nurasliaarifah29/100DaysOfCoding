import java.util.Scanner;
public class day97 {

    static int hitung(int n) {
        if (n == 0) {
            return 0;
        }

        return n + hitung(n - 1);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = s.nextInt();

        System.out.println("Hasil penjumlahan = " + hitung(n));
    }
}
