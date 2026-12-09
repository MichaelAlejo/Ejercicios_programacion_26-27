import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class repetits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        String[] frase = new String[total];
        int cont_t = 0;

        while (total > cont_t){
            frase[cont_t] = sc.next();
            cont_t++;
        }


        int cont_v = 0;

        while (total > cont_v){
            int revisar = 0;
            while (cont_v > revisar){
                if (frase[cont_v].equals(frase[revisar])){
                    break;
                }
                revisar++;
            }
            System.out.print(frase[cont_v] + " ");
            cont_v++;
        }
    }
}