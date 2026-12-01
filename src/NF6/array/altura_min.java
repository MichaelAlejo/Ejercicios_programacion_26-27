import java.util.Locale;
import java.util.Scanner;

public class altura_min {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int nens_tot = sc.nextInt();
        float[] altura_nen = new float[nens_tot];
        int cont_n = 0;
        int cont_arr = 0;

        while (nens_tot > cont_arr){
            altura_nen[cont_arr] = sc.nextFloat();
            cont_arr++;
        }
        float altura_p = sc.nextFloat();
        int num_arr = 0;
        while (nens_tot > cont_n){
            if (altura_nen[num_arr] >= altura_p){
                System.out.println("SI");
            }
            else {
                System.out.println("NO");
            }
            cont_n++;
            num_arr++;
        }

    }
}