import java.util.Scanner;

public class Q05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite n (≥ 1): ");
        int n = sc.nextInt();

        int a = 0, b = 1, cont = 0;
        System.out.print("Sequência de Fibonacci: ");
        while (cont < n) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
            cont++;
        }
        System.out.println();
    }
}


