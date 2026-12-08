import java.util.Locale;
import java.util.Scanner;

public class sumands {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int codi = sc.nextInt();
        int total = sc.nextInt();
        int[] numeros = new int[total];
        int cont = 0;

        while (total > cont){
            numeros[cont] = sc.nextInt();
            cont++;
        }

        int cont_n1 = 0;

        while (total > cont_n1){
            int cont_n2 = cont_n1 + 1;
            while (total > cont_n2){
                if (numeros[cont_n1] + numeros[cont_n2] == codi){
                    System.out.println(numeros[cont_n1] + " " + numeros[cont_n2]);
                    return;
                }
                cont_n2++;
            }
            cont_n1++;
        }
        System.out.println("-1" + " " + "-1");


    }
}