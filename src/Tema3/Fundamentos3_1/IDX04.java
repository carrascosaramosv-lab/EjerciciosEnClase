////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Lee 5 números enteros y guárdalos en un array. Después pide una posición y muestra el valor que hay
en ella. Si la posición no existe, muestra «Posición no válida» en lugar de dejar que el programa falle.
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////



package Tema3.Fundamentos3_1;
import  java.util.Scanner;
import java.util.Arrays;
public class IDX04 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int[] n = new int[5];
        System.out.println("Introduce 5 números: ");
        for (int i = 0; i<5;i++) {
            int num = sc.nextInt();
            n[i]=num;
        }
        System.out.println("Que posición quieres saber?");
        int pos = sc.nextInt();

        if(pos>0 && pos<6) {
            System.out.println(n[pos-1]);
        }else{
            System.out.println("Posición no válida.");
        }

    }
}
