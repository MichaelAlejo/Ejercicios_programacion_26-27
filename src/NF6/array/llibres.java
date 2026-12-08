import java.util.Locale;
import java.util.Scanner;

public class llibres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        sc.nextLine();
        String[] libro = new String[total];
        int[] cantidad =  new int[total];
        int cont_l = 0;

        while (total > cont_l){
            libro[cont_l] = sc.next();
            cont_l++;
        }

        int cont_c = 0;
        while (total > cont_c){
            cantidad[cont_c] = sc.nextInt();
            cont_c++;
        }

        int menos = cantidad[0];
        int cont_m = 0;
        while (total > cont_m){
            if (menos > cantidad[cont_m]){
                menos = cantidad[cont_m];
            }
            cont_m++;
        }

        System.out.println("el llistat de llibres que menys tenim són:");
        int cont_f = 0;
        while (total > cont_f){
            if (menos == cantidad[cont_f]){
                System.out.println(libro[cont_f] + " " + cantidad[cont_f]);
            }
            cont_f++;
        }

    }
}