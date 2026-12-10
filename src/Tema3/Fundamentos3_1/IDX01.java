////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Dado el array {4, 8, 15, 16, 23, 42, 7}, muestra el primer elemento, el último (sin escribir el número 6) y
el que ocupa la posición central (calculada con length).
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

package Tema3.Fundamentos3_1;
import java.util.Arrays;
public class IDX01 {
    public static void main(String[]args){

        int[] num = {4, 8, 15, 16, 23, 42, 7};
        System.out.print(num[0]+" "+num[num.length-1]+" "+num[num.length/2]);
    }
}
