import java.util.Locale;
import java.util.Scanner;

public class ordenar_seq {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        int[] numeros = new int[total];
        int cont_t = 0;

        while (total > cont_t){
            numeros[cont_t] = sc.nextInt();
            cont_t++;
        }

        int[] ordenado = new int[total];
        int ord = 0;
        int ord2= 1;
        while(total > ord2){
            if (numeros[ord] > numeros[ord2]){
                if(ord2 != total -1) {
                    ordenado[ord2 -1] = numeros[ord2 ];
                    ordenado[ord +1] = numeros[ord ];
                }

            }
            ordenado[ord2] = ordenado[ord2];
                ord++;
                ord2++;

        }

        int most = 0;
        while(total > most){
            System.out.print(ordenado[most] + " ");
            most++;
        }
    }
}