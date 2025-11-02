import java.util.Scanner;

public class BilanganMaxmin {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int max, min, n;

        System.out.println("Masukkan 10 bilangan:");
        n = input.nextInt();
        max = min = n;

        for (int i = 1; i < 10; i++) {
            n = input.nextInt();
            if (n > max) max = n;
            if (n < min) min = n;
        }

        System.out.println("Bilangan terbesar: " + max);
        System.out.println("Bilangan terkecil: " + min);

    }
    
}
