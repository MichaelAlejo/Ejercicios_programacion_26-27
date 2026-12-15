import java.util.Locale;
import java.util.Scanner;

public class llibres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        String array[] = new String[total];

        for (int i = 0; i < total; i++) {
            array[i] = sc.next();
        }

        int array2[] = new int[total];
        for (int i = 0; i < total; i++) {
            array2[i] = sc.nextInt();
        }

        int menor = array2[0];
        for (int i = 1; i < total; i++) {
            if (menor > array2[i]){
                menor = array2[i];
            }
        }

        System.out.println("el llistat de llibres que menys tenim són:");
        for (int i = 0; i < total; i++) {
            if (menor == array2[i]){
                System.out.println(array[i] + " " + array2[i]);
            }
        }
    }
}
