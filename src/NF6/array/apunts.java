import java.util.Locale;
import java.util.Scanner;

public class apunts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int num_tot = sc.nextInt();
        int[] numero = new int[num_tot];
        String[] frase = new String[num_tot];
        int cont_arr = 0;

        while (num_tot > cont_arr) {
            numero[cont_arr] = sc.nextInt();
            frase[cont_arr] = sc.nextLine();
            cont_arr++;
        }
        String[] ordenado = new String[num_tot];
        int cont_orden = 0;
        while (num_tot > cont_orden){

        }
    }
}