import java.util.Locale;
import java.util.Scanner;

public class igual_ultim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        int array[] = new int[total];

        for (int i = 0; i < total; i++) {
            array[i] = sc.nextInt();
        }

        int veces = 0;

        for (int i = 1; i < total; i++) {
            if (array[total -1] == array[i - 1]){
                veces++;
            }
        }
        System.out.println(veces);

    }
}
