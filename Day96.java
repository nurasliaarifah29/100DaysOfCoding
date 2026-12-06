import java.util.Scanner;
public class day96 {

    static int luasPersegi(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Masukkan sisi: ");
        int sisi = s.nextInt();

        int hasil = luasPersegi(sisi);

        System.out.println("Luas persegi = " + hasil);
    }
}
