import java.util.Locale;
import java.util.Scanner;

public class apunts {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        String array[] = new String[total];

        for (int i = 0; i < total; i++) {
            int numero = sc.nextInt();
            array[numero -1] = sc.nextLine();
        }
        for (int i = 0; i < total; i++) {
            System.out.println(i + 1 + " " + array[i]);
        }

    }
}
