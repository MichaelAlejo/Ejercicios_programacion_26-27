import java.util.Locale;
import java.util.Scanner;

public class cuantas_veces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        String[] pals = new String[total];

        for (int i = 0; i < total; i++) {
            pals[i] = sc.next();
        }

        sc.nextLine();
        sc.nextLine();
        String palabra = sc.nextLine();
        int totalp = 0;

        for (int i = 0; i < total; i++) {
            if (pals[i].equals(palabra)){
                totalp++;
            }
        }
        System.out.println(totalp);


    }
}