import java.util.Scanner;

public class Q04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número (0 a 20): ");
        int n = sc.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Número fora do intervalo permitido!");
            return;
        }

        long fatorial = 1;
        for (int i = 1; i <= n; i++) {
            fatorial *= i;
        }

        System.out.println(n + "! = " + fatorial);
    }
}


