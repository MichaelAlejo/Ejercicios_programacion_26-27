import java.util.Locale;
import java.util.Scanner;

public class del_reves {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        int array[] = new int[total];

        for (int i = 0; i < total; i++) {
            array[i] = sc.nextInt();
        }

        int repetir = total -1;

        for (int i = 0; i < total; i++) {
            System.out.print(array[repetir] + " ");
            repetir--;
        }

    }
}
