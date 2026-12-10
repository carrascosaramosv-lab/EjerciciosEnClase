////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Guarda en un array los nombres de los días de la semana, de lunes a domingo. Pide un número del 1 al 7 y muestra
el día correspondiente. Si el número no está entre 1 y 7, muestra «Día no válido».
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

package Tema3.Fundamentos3_1;
import java.util.Scanner;
import java.util.Arrays;
public class IDX03 {
    public static void main(String[]args){

        System.out.println("Introduce un dia del 1 al 7: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        String[] dia={"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        if(num>0 && num<8){
            System.out.println(dia[num-1]);
        }else{
            System.out.println("ERROR:Día no válido.");
        }
    }
}
