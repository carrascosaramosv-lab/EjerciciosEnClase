////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Pide por teclado un tamaño n, crea un array de n enteros con todas sus posiciones a 1 y muéstralo.
Prueba con n = 0 y explica en un comentario qué ocurre.
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

package Tema3.Fundamentos3_1;
import java.util.Arrays;
import java.util.Scanner;
public class CRE07 {
    public static void main(String[]args){

        System.out.println("INTRODUCE EL TAMAÑO DE LA LISTA");
        Scanner sc = new Scanner(System.in); // CREO UN OBJETO QUE PIDE Y LEE POR TECLADO
        int n = sc.nextInt(); //INTRODUCE UN NUMERO QUE MARCARA EL TAMAÑO DEL ARRAY
        int[] num=new int[n]; // CREO EL OBJETO PARA GUARDAR LOS DATOS AGRUPADONLOS EN DICHO OBJETO
        for (int i=0;i<=num.length-1;i++){ //creo un bucle para que en cada posicion de la lista guarde 1
            num[i]=1;

        }
        System.out.println(Arrays.toString(num));//Paso el array a tipo String y lo Imprimo por pantalla.
    }
}
