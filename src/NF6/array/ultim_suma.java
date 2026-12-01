import java.util.Locale;
import java.util.Scanner;

public class ultim_suma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int num_tot = sc.nextInt();
        int[] numeros = new int[num_tot];
        int cont_arr = 0;

        while (num_tot > cont_arr) {
            numeros[cont_arr] = sc.nextInt();
            cont_arr++;
        }
        int cont_n = 0;
        int ultimo = numeros[num_tot - 1];

        while (num_tot > cont_n){
            int num_sum = numeros[cont_n];
            System.out.print(ultimo + num_sum + " ");
            cont_n++;
        }

    }
}