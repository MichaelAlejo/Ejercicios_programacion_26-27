import java.util.Locale;
import java.util.Scanner;

public class sequencia_igual {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int num_tot1 = sc.nextInt();
        int[] numeros1 = new int[num_tot1];
        int cont_arr1 = 0;

        while (num_tot1 > cont_arr1) {
            numeros1[cont_arr1] = sc.nextInt();
            cont_arr1++;
        }

        int num_tot2 = sc.nextInt();
        int[] numeros2 = new int[num_tot2];
        int cont_arr2 = 0;

        while (num_tot2 > cont_arr2) {
            numeros2[cont_arr2] = sc.nextInt();
            cont_arr2++;
        }

        int cont_num = 0;
        int num_arr = 0;

        while (cont_num < num_tot2 && num_tot1 == num_tot2){
            if (numeros1[num_arr] != numeros2[num_arr]){
                break;
            }
            num_arr++;
            cont_num++;
        }
        if (num_tot2 == cont_num){
            System.out.println("true");
        }
        else {
            System.out.println("false");
        }
    }
}