public class day95 {
    static int tambah(int a, int b) {
        return a + b;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

    static int kali(int a, int b) {
        return a * b;
    }

    static double bagi(int a, int b) {
        return (double) a / b;
    }

    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        System.out.println("Penjumlahan = " + tambah(a, b));
        System.out.println("Pengurangan = " + kurang(a, b));
        System.out.println("Perkalian = " + kali(a, b));
        System.out.println("Pembagian = " + bagi(a, b));
    }
}
