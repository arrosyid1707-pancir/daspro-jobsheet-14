import java.util.Scanner;
public class Percobaan3mod {
    static double hitungLaba(double saldo, int tahun, double persenLaba) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return ((1 + (persenLaba / 100)) * hitungLaba(saldo, tahun - 1, persenLaba));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal, persenLaba;
        int tahun;

        System.out.print("Jumlah saldo awal : ");
        saldoAwal = sc.nextDouble();
        System.out.print("Persentase laba (%) : ");
        persenLaba = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        tahun = sc.nextInt();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun : ");
        System.out.println(hitungLaba(saldoAwal, tahun, persenLaba));
    }
}