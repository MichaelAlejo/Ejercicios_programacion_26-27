import java.util.Locale;
import java.util.Scanner;

public class orden_eliminar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        int[] numeros = new int[total];

        for (int leer = 0; leer < total; leer++) {
            numeros[leer] = sc.nextInt();
        }
        for (int i = 0; i < total; i++) {
            int menor = i;
            for (int j = i + 1; j < total; j++) {
                if (numeros[j] < numeros[menor]) {
                    menor = j;
                }
            }
            int temporal = numeros[i];
            numeros[i] = numeros[menor];
            numeros[menor] = temporal;
        }

        System.out.print(numeros[0] + " ");
        for (int i = 1; i < total; i++) {
            int j = 0;
            for (j = 0; j < i; j++) {
                if (numeros[j] == (numeros[i])) {
                    break;
                }
            }
            if (j == i) {
                System.out.print(numeros[i] + " ");
            }
        }
    }
}


