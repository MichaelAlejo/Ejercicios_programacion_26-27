import java.util.Locale;
import java.util.Scanner;

public class escala_cartes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        int array[] = new int[total];

        for (int i = 0; i < total; i++) {
            array[i] = sc.nextInt();
        }
        for (int i = 0; i < total; i++) {
            int menor2 = i;
            for (int j = i + 1; j < total; j++) {
                if (array[j] < array[menor2]) {
                    menor2 = j;
                }
            }
            int temporal = array[i];
            array[i] = array[menor2];
            array[menor2] = temporal;
        }
        for (int i = total -1; i >= 0; i--) {
            System.out.print(array[i] + " ");
        }

        boolean escala = true;

        for (int i = 0; i < total -1; i++) {
            if (array[i +1] != array[i] + 1){
                escala = false;
            }
        }
        System.out.println();
        System.out.println("La carta més gran és: " + array[total -1]);
        System.out.println("La carta més petita és: " + array[0]);
        System.out.println("La carta del mig és: " + array[(total -1) / 2]);
        if (escala == true) {
            System.out.println("Es tracta d'una escala: SI" );
        }
        else if (escala == false){
            System.out.println("Es tracta d'una escala: NO" );
        }

    }
}
