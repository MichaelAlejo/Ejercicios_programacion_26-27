import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class sumar_filas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int filas = sc.nextInt();
        int columnas = sc.nextInt();
        int[][] numero = new int[filas][columnas];

        for (int i = 0; i < filas; i++) {
            int suma = 0;
            for (int j = 0; j < columnas; j++) {
                numero[i][j] = sc.nextInt();
                suma = suma + numero[i][j];
            }
            System.out.println(suma);
        }
    }
}