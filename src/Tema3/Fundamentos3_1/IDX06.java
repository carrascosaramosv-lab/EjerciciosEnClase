////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Rellena un array de 15 enteros con los 15 primeros términos de la serie de Fibonacci (0, 1, 1, 2, 3, 5, 8…),
calculando cada posición a partir de las dos anteriores. Muestra el array.
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////





package Tema3.Fundamentos3_1;
import java.util.Scanner;
import java.util.Arrays;
public class IDX06 {
    public static void main(String[]args){
        int [] fibonacci = new int[15];
        fibonacci[0]=0;
        fibonacci[1]=1;
        for (int i = 1;i< fibonacci.length-1;i++){
            fibonacci[i+1]=fibonacci[i]+fibonacci[i-1];
        }
        System.out.print(Arrays.toString(fibonacci));



    }
}
