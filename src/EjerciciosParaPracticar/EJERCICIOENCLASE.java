
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
mi mama me mima mucho , yo mimo a mi mamá
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////



package EjerciciosParaPracticar;
import java.util.Scanner;
import java.util.Arrays;
public class EJERCICIOENCLASE {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String texto = "Mi mama me mima mucho , yo mimo a mi mamá";
        int m = 0;
        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == 'm' || texto.charAt(i) == 'M') {
                m++;
            }
        }
        System.out.print(m);

        sc.close();
    }
}
