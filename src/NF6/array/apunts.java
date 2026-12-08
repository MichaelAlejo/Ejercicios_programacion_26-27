import java.util.Locale;
import java.util.Scanner;

public class apunts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        String[] ordenado = new String[total];
        int cont_t = 0;

        while (total > cont_t){
            int linea = sc.nextInt();
            ordenado[linea - 1] = sc.nextLine();
            cont_t++;
        }

        int cont_m = 0;
        int num = 1;
        while(total > cont_m){
            System.out.println(num + " " + ordenado[cont_m]);
            cont_m++;
            num++;
        }

    }
}