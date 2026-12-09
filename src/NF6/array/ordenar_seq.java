import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class ordenar_seq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        int[] numeros = new int[total];
        int cont_t = 0;

        while (total > cont_t){
            numeros[cont_t] = sc.nextInt();
            cont_t++;
        }

        int cont_o = 0;

    }
}