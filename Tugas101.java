import java.util.Scanner;

public class Tugas101 {
    static int jumlahGanjilRekursif(int n) {
        int sukuGanjil = 2 * n - 1;
        if (n == 1) {
            System.out.print(sukuGanjil);
            return sukuGanjil;
        } else {
            int hasilSebelumnya = jumlahGanjilRekursif(n - 1);
            System.out.print(" + " + sukuGanjil);
            return hasilSebelumnya + sukuGanjil;
        }
    }

    static int jumlahGanjilIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int sukuGanjil = 2 * i - 1;
            System.out.print(sukuGanjil);
            if (i < n) {
                System.out.print(" + ");
            }
            total += sukuGanjil;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println("\nRekursif:");
        int hasilRekursif = jumlahGanjilRekursif(n);
        System.out.println(" = " + hasilRekursif);

        System.out.println("\nIteratif:");
        int hasilIteratif = jumlahGanjilIteratif(n);
        System.out.println(" = " + hasilIteratif);
    }
}