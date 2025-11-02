import java.util.Scanner;

public class JumlahRatarata {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        int n, total = 0, bil;
        double rata;

        System.out.print("Masukkan jumlah bilangan: ");
        n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Bilangan ke-" + i + ": ");
            bil = input.nextInt();
            total += bil;
        }

        rata = (double) total / n;
        System.out.println("Total = " + total);
        System.out.println("Rata-rata = " + rata);

    }
    
}
