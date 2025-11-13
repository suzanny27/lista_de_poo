import java.util.Scanner;

public class Q07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos números? ");
        int N = sc.nextInt();

        int[] v = new int[N];
        for (int i = 0; i < N; i++) {
            System.out.print("v[" + i + "] = ");
            v[i] = sc.nextInt();
        }

        System.out.print("Digite o valor a procurar: ");
        int x = sc.nextInt();

        int cont = 0;
        for (int valor : v)
            if (valor == x) cont++;

        System.out.println("O número " + x + " aparece " + cont + " vezes.");
    }
}

