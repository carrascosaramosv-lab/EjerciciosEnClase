////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Crea un array de 26 caracteres con las letras mayúsculas de la 'A' a la 'Z' sin escribirlas una a
una. Muéstralas separadas por espacios.


 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


package Tema3.Fundamentos3_1;
import java.util.Arrays;
public class CRE08 {
    public static void main(String[]args){

        int [] abc = new int[26];
        for (char letra ='A';letra <='Z';letra++){
            System.out.print(letra+" ");
        }

    }

}
