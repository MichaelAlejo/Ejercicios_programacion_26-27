import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class repetits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        String[] frase = new String[total];

        for (int i = 0; i < total; i++) {
            frase[i] = sc.next();
        }

        System.out.print(frase[0] + " ");

        for (int i = 1; i < total; i++) {
            int j = 0;
            for (j = 0; j < i; j++) {
                if (frase[j].equals(frase[i])){
                    break;
                }
            }
            if (j == i){
                System.out.print(frase[i] + " ");
            }

        }
    }
}