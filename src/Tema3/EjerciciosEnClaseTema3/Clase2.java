package Tema3.EjerciciosEnClaseTema3;
import java.util.Scanner;
import java.util.Arrays;
public class Clase2 {
    public static void main(String[]args){

        boolean mina = true;

        int[][] buscaMinas= new int [10][10];
        System.out.println("Introduce el numero de filas y de columnas");
        Scanner sc = new Scanner(System.in);
        int filas=sc.nextInt();
        int columnas=sc.nextInt();
        double numMinas=(filas*columnas)*0.1;

        for(int i =0)

        for (int i = 0;i<=buscaMinas.length;i++){
            if(i==mina)
        }


    }
}
