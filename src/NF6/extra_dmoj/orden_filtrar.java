import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class orden_filtrar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        int[] num = new int[total];

        for (int i = 0; i < total; i++) {
            num[i] = sc.nextInt();
        }
        Arrays.sort(num);
        int numero = sc.nextInt();

        for (int i = 0; i < total; i++) {
            if (num[i] != numero){
                System.out.print(num[i] + " ");
            }
        }



    }
}