import java.util.Scanner;

public class AngkaGanjil {
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n, total = 0, angka = 1;

        System.out.print("Masukkan banyak angka: ");
        n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(angka + " ");
            total += angka;
            angka += 2;
        }

         System.out.println("\n Total Penjumlahan: " + total);
    }
}
