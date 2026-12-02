import java.util.Locale;
import java.util.Scanner;

public class reverse_string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        String paraula = sc.nextLine();

        char[] paraulach = paraula.toCharArray();

        int total_l = paraulach.length - 1;
        int total_c = paraulach.length;
        int total_v = 0;

        while (total_c > total_v){
            System.out.print(paraulach[total_l]);
            total_v++;
            total_l--;
        }
    }
}