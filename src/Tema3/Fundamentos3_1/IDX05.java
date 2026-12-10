////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Dado un array de 6 enteros, pide dos posiciones e intercambia los valores que hay en ellas. Comprueba
que ambas posiciones existen antes de intercambiar.
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////




package Tema3.Fundamentos3_1;
import java.util.Scanner;
import java.util.Arrays;
public class IDX05 {
    public static void main(String[]args){

        System.out.println("Introduce 6 números: ");
        Scanner sc = new Scanner(System.in);
        int [] num = new int[6];
        for (int i = 0; i<6;i++){
             num[i] =sc.nextInt();
        }
        System.out.print("Introduce dos posiciones: ");
        int pos1 = sc.nextInt();
        int pos2 = sc.nextInt();
        if (pos1>0 && pos1<7 && pos2>0 && pos2<7){
            int aux = 0;
            aux=num[pos1];
            num[pos1]=num[pos2];
            num[pos2]=aux;
            System.out.println(Arrays.toString(num));
        }else {
            System.out.println("ERROR:Posición no válida.");
        }




    }
}
