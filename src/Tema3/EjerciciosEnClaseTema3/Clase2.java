package Tema3.EjerciciosEnClaseTema3;
import java.util.Scanner;
import java.util.Arrays;
public class Clase2 {
    public static void main(String[]args){



        System.out.println("Introduce el numero de filas y de columnas");
        Scanner sc = new Scanner(System.in);
        int filas=sc.nextInt(); //Introduce el número de filas
        int columnas=sc.nextInt();// Introduce el número de columnas

        int[][] buscaMinas= new int [filas][columnas];

        int numMinas=(int)((filas*columnas)*0.1); //las minas son 10% del tamaño.
        int mina=0;
        int[][] buscacadenas={};
        for(int i =0;i<=numMinas;i++){ //bucle para colocar las minas
            int minax = (int) (Math.random() * (buscacadenas.length-1));
            int minay = (int) (Math.random() * (buscacadenas.length-1));
            buscaMinas[minax][minay]=-1;//donde hay mina pongo -1
            int minasCerca = 0;
            if(buscaMinas[minax][minay]==-1){ //Si en la coordenada ya hay una mina (-1) entro
                i--;                        //Le resto 1 al contador y vuelvo a la cabecera para que vuelva a poner minas
                continue;
            }

            //reviso las casillas colindantes
            for (int cadenaFila=-1;cadenaFila<=1;cadenaFila++){  //recorro filas colindantes
                for(int cadenaColumna=-1;cadenaColumna<=1;cadenaColumna++){ //recorro columnas colindantes
                    if(cadenaFila==0 && cadenaColumna==0){   //Si la celda vale 0 salto
                        continue;
                    }
                    int vecinaFila = filas + cadenaFila;
                    int vecinaColumna = columnas + cadenaColumna;

                    if(vecinaFila>=0 && vecinaFila<buscaMinas.length && vecinaColumna>=0 && vecinaColumna<buscaMinas[vecinaFila].length){
                        if(buscaMinas[vecinaFila][vecinaColumna]==-1){
                            minasCerca++;
                        }
                    }





                }
            }
        }




    }
}
