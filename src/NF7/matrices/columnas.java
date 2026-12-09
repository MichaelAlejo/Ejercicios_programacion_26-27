import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class columnas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int filas = sc.nextInt();
        int columnas = sc.nextInt();
        int[][] numero = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                numero[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < columnas; i++) {
            int suma = 0;
            for (int j = 0; j < filas; j++) {
                suma = suma +  numero[j][i];
            }
            System.out.print(suma + " ");
        }


    }
}