////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Declara un array de 5 enteros llamado notas con los valores 7, 5, 9, 4 y 8 usando llaves. Muestra
 su contenido con Arrays.toString y, en otra línea, su tamaño.
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////



package Tema3.Fundamentos3_1;
import java.util.Arrays;
import java.util.Scanner;
public class CRE01 {
    public static void main(String[]args){
        int[] n1={7,5,9,4,8}; //AQUÍ ESTOY HACIENDO UN VECTOR DE IPO ENTERO CON LOS VALORES YA ASIGNADOS.
        System.out.println("Contenido : " + Arrays.toString(n1));
        System.out.println("Tamaño: " + n1.length);

    }
}
