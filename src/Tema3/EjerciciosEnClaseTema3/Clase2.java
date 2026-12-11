package Tema3.EjerciciosEnClaseTema3;
import java.util.Scanner;
import java.util.Arrays;
public class Clase2 {
    public static void main(String[]args){



        int[][] buscaMinas= new int [10][10];
        System.out.println("Introduce el numero de filas y de columnas");
        Scanner sc = new Scanner(System.in);
        int filas=sc.nextInt(); //Introduce el número de filas
        int columnas=sc.nextInt();// Introduce el número de columnas
        double numMinas=(filas*columnas)*0.1; //las minas son 10% del tamaño.
        int mina=0;
        int[][] buscaminas={};
        for(int i =0;i<=numMinas;i++){ //bucle para colocar las minas
            int minax = (int) (Math.random() * 10);
            int minay = (int) (Math.random() * 10);
            buscaMinas[minax][minay]=-1;//donde hay mina pongo -1
            for (int cadena=-1;cadena<=1;cadena++){ //reviso las casillas colindantes de donde hago click
                buscaminas[minax+cadena][minay+cadena];
            }
        }




    }
}
