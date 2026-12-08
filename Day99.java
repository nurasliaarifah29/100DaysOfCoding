import java.util.Scanner;
public class day99 {

    static boolean cekPrima(int n, int pembagi) {
        if (n < 2) {
            return false;
        }

        if (pembagi > n / pembagi) {
            return true;
        }

        if (n % pembagi == 0) {
            return false;
        }

        return cekPrima(n, pembagi + 1);
    }

    static void cetakPrima(int angka, int n) {
        if (angka > n) {
            return;
        }

        if (cekPrima(angka, 2)) {
            System.out.print(angka + " ");
        }

        cetakPrima(angka + 1, n);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = s.nextInt();

        System.out.println("Bilangan prima dari 1 sampai " + n + ":");

        cetakPrima(1, n);
    }
}
