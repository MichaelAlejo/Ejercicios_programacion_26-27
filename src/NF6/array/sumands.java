import java.util.Locale;
import java.util.Scanner;

public class sumands {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int codi = sc.nextInt();
        int total = sc.nextInt();
        int array[] = new int[total];

        for (int i = 0; i < total; i++) {
            array[i] = sc.nextInt();
        }

        for (int i = 0; i < total; i++) {
            for (int j = 1; j < total; j++) {
                if (array[i] + array[j] == codi && array[i] != array[j]){
                    System.out.println(array[i] + " " + array[j]);
                    return;
                }
            }
        }
        System.out.println("-1 " + "-1");

    }
}
