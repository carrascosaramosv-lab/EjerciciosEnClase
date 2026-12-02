////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Crea un array de 6 números double sin darle valores y muéstralo. Después guarda 1.5 en la posición 2 y 3.25 en
la posición 5 y vuelve a mostrarlo.
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


package Tema3.Fundamentos3_1;
import java.util.Scanner;
import java.util.Arrays;
public class CRE02 {
    public static void main(String[]args){
        double [] n = new double [6]; //aquí estoy dicendo que es un vector de tipo doble y creo objeto de tamaño 6
        System.out.println(Arrays.toString(n));
        n[1]=1.5;
        n[4]=3.25;
        System.out.println(Arrays.toString(n));

    }
}
