import java.util.Scanner;

public class FloydTriangle {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        int n, k = 1;

        System.out.print("Masukkan banyak baris: ");
        n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(k++ + " ");
            }
            System.out.println();
        } 
    }
}
