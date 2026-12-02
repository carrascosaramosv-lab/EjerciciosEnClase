////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Crea un array de 5 boolean y otro de 3 String sin asignarles
 ningún valor y muestra el contenido de ambos. Explica en un comentario por qué no se parecen.
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

package Tema3.Fundamentos3_1;
import java.util.Arrays;
public class CRE03 {
    public static void main(String[]args){

        boolean[] array1 = new boolean[5];
        String[] array2= new String[3];
        System.out.println(Arrays.toString(array1));//Cuando no se asigna ningún valor en boolean es false
        System.out.println(Arrays.toString(array2));//Cuando no se asigna ningún valor en String es null


    }
}
