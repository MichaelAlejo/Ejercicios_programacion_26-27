import java.util.Locale;
import java.util.Scanner;

public class igual_ultim {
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
        int cont_n = 1;
        int numero = 0;
        int igual = 0;

        while(num_tot > cont_n){
            if (numeros[num_tot - 1] ==  numeros[numero]){
                igual++;
            }
            cont_n++;
            numero++;
        }
        System.out.println(igual);
    }
}