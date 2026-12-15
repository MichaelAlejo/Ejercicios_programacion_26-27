import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class repetits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        String[] frase = new String[total];

        for (int i = 0; i < total; i++) {
            frase[i] = sc.next();
        }

        // Recorre cada palabra del array una por una
        for (int i = 0; i < total; i++) {
            int j = 0; // Se declara fuera para poder comprobar su valor al salir del bucle
        
            // Mira todas las palabras anteriores a la posición 'i'
            for (j = 0; j < i; j++) {
                // Si encuentra una palabra igual, corta el bucle porque ya está repetida
                if (frase[j].equals(frase[i])) {
                    break;
                }
            }
        
            // Si 'j' llegó hasta 'i', significa que no hubo break (no estaba repetida) y la imprime
            if (j == i) {
                System.out.print(frase[i] + " ");
            }
        }
    }
}
