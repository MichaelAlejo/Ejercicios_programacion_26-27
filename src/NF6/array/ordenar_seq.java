import java.util.Locale;
import java.util.Scanner;

public class ordenar_seq1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total = sc.nextInt();
        int[] numeros = new int[total];

        for (int leer = 0; leer < total; leer++) {
            numeros[leer] = sc.nextInt();
        }
        // Recorre cada posición del array para ir colocando el menor en su sitio
        for (int i = 0; i < total; i++) {
    
            int menor = i; // Guarda la posición del más pequeño (empieza asumiendo que es 'i')
        
            // Busca en el resto del array si hay algún número más chico
            for (int j = i + 1; j < total; j++) {
                if (numeros[j] < numeros[menor]) {
                    menor = j; // Actualiza la posición del más pequeño
                }
            }
            // Intercambia el número actual (i) con el más pequeño encontrado (menor)
            int temporal = numeros[i];      // Guarda el de 'i' para no perderlo
            numeros[i] = numeros[menor];    // Pone el más pequeño en 'i'
            numeros[menor] = temporal;      // Mueve el guardado al hueco del menor
        }
        for (int i = 0; i < total; i++) {
            System.out.print(numeros[i] + " ");
        }
    }
}
