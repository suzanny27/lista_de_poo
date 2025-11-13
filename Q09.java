import java.util.Scanner;

public class Q09 {
    static int buscaBinaria(int[] v, int x) {
        int ini = 0, fim = v.length - 1;
        while (ini <= fim) {
            int meio = (ini + fim) / 2;
            if (v[meio] == x) return meio;
            else if (v[meio] < x) ini = meio + 1;
            else fim = meio - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = {1, 3, 5, 7, 9, 11, 15};
        System.out.print("Digite o número a buscar: ");
        int x = sc.nextInt();

        int pos = buscaBinaria(v, x);
        if (pos >= 0)
            System.out.println("Encontrado na posição " + pos);
        else
            System.out.println("Elemento não encontrado.");
    }
}

