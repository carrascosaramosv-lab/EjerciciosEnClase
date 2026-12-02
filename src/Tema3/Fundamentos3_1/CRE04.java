////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Define un array de 12 números enteros con nombre num. Asigna los valores según la tabla siguiente y muestra el
contenido de todos los elementos. ¿Qué sucede con los valores de los elementos que no han sido inicializados?
Posición 0: 39 · posición 1: −2 · posición 4: 0 · posición 6: 14 · posición 8: 5 · posición 9: 120.

 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


package Tema3.Fundamentos3_1;
import java.util.Arrays;
public class CRE04 {
    public static void main(String[]args){

        int[] num = new int[12];
        num[0]=39;
        //Array num[] en la posición 0 tiene guardado el valor 39.
        num[1]=-2;
        num[4]=0;
        num[6]=14;
        num[8]=5;
        num[9]=120;

        System.out.println(Arrays.toString(num));

    }
}
//Los valores de los elementos que no han sido inicializados valen 0.