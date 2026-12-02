import java.util.Locale;
import java.util.Scanner;

public class buscar_lletra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        String paraula = sc.nextLine();
        char letra = sc.nextLine().charAt(0);

        char[] paraulach = paraula.toCharArray();

        int total = 0;
        int total_l = paraulach.length;
        int total_v = 0;

        while (total_l > total_v){
            if (letra == paraulach[total_v]){
                total++;
            }
            total_v++;
        }
        System.out.println(total);
    }
}