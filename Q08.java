import java.util.Arrays;
import java.util.Scanner;

public class Q08 {
    static void selectionSort(int[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < v.length; j++)
                if (v[j] < v[min]) min = j;

            int temp = v[i];
            v[i] = v[min];
            v[min] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tamanho do vetor: ");
        int n = sc.nextInt();
        int[] v = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("v[" + i + "] = ");
            v[i] = sc.nextInt();
        }

        System.out.println("Antes: " + Arrays.toString(v));
        selectionSort(v);
        System.out.println("Depois: " + Arrays.toString(v));
    }
}

