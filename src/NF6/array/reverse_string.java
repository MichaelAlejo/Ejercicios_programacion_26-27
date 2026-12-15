import java.util.Locale;
import java.util.Scanner;

public class reverse_string {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        String frase = sc.nextLine();
        char letra = sc.next().charAt(0);
        char array[] = frase.toCharArray();

        int total = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == letra){
                total++;
            }
        }
        System.out.println(total);
    }
}
