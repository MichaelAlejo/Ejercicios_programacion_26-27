import java.util.Locale;
import java.util.Scanner;

public class altura_min {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        int total =  sc.nextInt();
        float array[] = new float[total];
        
        for (int i = 0; i < total; i++) {
            array[i] = sc.nextFloat();
        }
        
        float altura_min = sc.nextFloat();
        
        for (int i = 0; i < total; i++) {
                if(array[i] >= altura_min){
                    System.out.println("SI");
                }
                else{
                    System.out.println("NO");
                }
            }
    }
}
