import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class uns_cero_matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int filas = sc.nextInt();
        int columnas = sc.nextInt();
        int[][] numero = new int[filas][columnas];
        int ceros = 0;
        int unos = 0;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                numero[i][j] = sc.nextInt();
                if (numero[i][j] == 0){
                    ceros++;
                }
                else{
                    unos++;
                }
            }
        }
        System.out.print(ceros + " " + unos);

    }
}