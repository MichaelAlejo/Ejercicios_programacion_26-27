import java.util.Locale;
import java.util.Scanner;

public class sequencia_igual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total1 = sc.nextInt();
        int array[] = new int[total1];

        for (int i = 0; i < total1; i++) {
            array[i] = sc.nextInt();
        }
        int total2 = sc.nextInt();
        int array2[] = new int[total2];

        if (total1 != total2){
            System.out.println(false);
            return;
        }
        for (int i = 0; i < total1; i++) {
            array2[i] = sc.nextInt();
        }
        for (int i = 0; i < total2; i++) {
            if (array[i] != array2[i]){
                System.out.println(false);
                return;
            }
        }
        System.out.println(true);
    }
}
