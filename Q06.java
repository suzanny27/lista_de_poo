import java.util.Scanner;

public class Q06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantos números (1–100)? ");
        int N = sc.nextInt();

        if (N < 1 || N > 100) {
            System.out.println("Quantidade inválida!");
            return;
        }

        double[] v = new double[N];
        double soma = 0, min = Double.MAX_VALUE, max = Double.MIN_VALUE;

        for (int i = 0; i < N; i++) {
            System.out.print("v[" + i + "] = ");
            v[i] = sc.nextDouble();
            soma += v[i];
            if (v[i] < min) min = v[i];
            if (v[i] > max) max = v[i];
        }

        System.out.println("Soma = " + soma);
        System.out.println("Média = " + (soma / N));
        System.out.println("Mínimo = " + min);
        System.out.println("Máximo = " + max);
    }
}


