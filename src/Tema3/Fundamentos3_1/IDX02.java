////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Dado el array {3, 6, 9, 12}, intercambia el primer y el último elemento sin usar bucles. Muestra el array resultante.
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////




package Tema3.Fundamentos3_1;
import java.util.Arrays;
public class IDX02 {
    public static void main(String[]args){

        int[] num = {3, 6, 9, 12};
       /* int[] n = new int [num.length+1];
        n[4]=n[0];
        n[0]=n[3];
        n[3]=n[4];*/
        int temp = num[0]; // creo un variable aux no hace falta hacer otro array mas grande e intercambiar.
        num[0]= num[num.length-1];
        num[num.length-1]=temp;
        System.out.println(Arrays.toString(num));

    }
}
