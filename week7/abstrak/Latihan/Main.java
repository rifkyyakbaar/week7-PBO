package week7.abstrak.Latihan;

public class Main {
    public static void main(String[] args) {
        Employe manager = new Employe("Andi", 10_000_000);
        Employe staff = new Employe("Budi", 5_000_000);

        System.out.println("=== Data Karyawan ===");

        System.out.println("Bonus: Rp " + manager.calculateBonus());
        System.out.println("---------------------------");
        System.out.println("Bonus: Rp " + staff.calculateBonus());
    }
}