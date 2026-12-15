import java.util.Locale;
import java.util.Scanner;

public class palindrom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        char[] palabra = sc.next().toCharArray();

        boolean igual = true;
        int fin = palabra.length -1;

        for (int i = 0; i < palabra.length; i++) {
            if (palabra[i] != palabra[fin]){
                igual = false;
                System.out.println(igual);
                return;
            }
            fin--;
        }
        System.out.println(igual);

    }
}