package Tema3.EjerciciosEnClaseTema3;
import java.util.Scanner;
import java.util.Arrays;
public class Clase2 {
    public static void main(String[]args){



        System.out.println("Introduce el numero de filas y de numColumnas");
        Scanner sc = new Scanner(System.in);
        int numFilas=sc.nextInt(); //Introduce el número de filas
        int numColumnas=sc.nextInt();// Introduce el número de columnas
        System.out.println("¿Que celda quieres ver?");
        int filaVer = sc.nextInt();
        int columnaVer = sc.nextInt();

        int[][] buscaMinas= new int [numFilas][numColumnas];
        boolean[][] visitados = new boolean[numFilas][numColumnas]; /*USO EL MISMO TAMAÑO QUE CON EL ARRAY buscaMinas[][] asi llevo el control de lo que se va revelamdo.*/

        int numMinas=(int)((numFilas*numColumnas)*0.1); //las minas son 10% del tamaño.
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
                for(int cadenaColumna=-1;cadenaColumna<=1;cadenaColumna++){ //recorro Columnas colindantes
                    if(cadenaFila==0 && cadenaColumna==0){   //Si la celda vale 0 salto
                        continue;
                    }
                    int vecinaFila = filaVer + cadenaFila; //Creo variable para ver la celdas que le rodean al punto seleccionado
                    int vecinaColumna = columnaVer + cadenaColumna;






                    if(vecinaFila>=0 && vecinaFila<buscaMinas.length && vecinaColumna>=0 && vecinaColumna<buscaMinas[vecinaFila].length){
                        if(buscaMinas[vecinaFila][vecinaColumna]==-1){
                            minasCerca++;
                        }
                    }

                }
            }




        }

        for (int i = 0;i< buscaMinas.length;i++){
            for (int j = 0;j<buscaMinas[i].length;j++){ //  estoy revisando las columnas de esa fila [i]
                if(visitados[i][j]){  // si ha visitado esa casilla la muestro y si no muestro una X
                    System.out.print(buscaMinas[i][j] + " ");
                }else{
                    System.out.println("X ");
                }


            }
            System.out.println();

        }



    }
    public static void descubrirCasilla(int[][] buscaMinas,boolean [][] visitados, int filaVer,int columnaVer){ //HAGO EN UN METEDO RECURSIVO
        if (filaVer<0 || filaVer>=buscaMinas.length || columnaVer<0 || columnaVer>=buscaMinas.length){ //VEO SI SALE LA COORDENADA DE LOS LÍMITES DEL TABLERO
            return;   //Y LO SACO DE MOMENTO SI CUMPLE LA CONDICIÓN
        }
        if(visitados[filaVer][columnaVer] || buscaMinas[filaVer][columnaVer]==-1){
            return;
        }

        visitados[filaVer][columnaVer]=true;

        if(buscaMinas[filaVer][columnaVer]==0){
            //reviso las casillas colindantes
            for (int cadenaFila=-1;cadenaFila<=1;cadenaFila++){  //recorro filas colindantes
                for(int cadenaColumna=-1;cadenaColumna<=1;cadenaColumna++){ //recorro Columnas colindantes
                    if(cadenaFila==0 && cadenaColumna==0){   //Si la celda vale 0 salto
                        continue;
                    }
                    int vecinaFila = filaVer + cadenaFila; //Creo variable para ver las celdas que le rodean al punto seleccionado
                    int vecinaColumna = columnaVer + cadenaColumna;




                    /*Compruebo que si la casilla tiene guardado un cero y si es asi reviso las colindantes para continuar la cadena.
                     Si casilla que estoy revisando tiene un numero mayor que cero ya indica que hay minas colindando y la descubre.*/

                    if(vecinaFila>=0 && vecinaFila<buscaMinas.length && vecinaColumna>=0 && vecinaColumna<buscaMinas[vecinaFila].length){
                         descubrirCasilla(buscaMinas,visitados,vecinaFila,vecinaColumna);
                    }
                }
            }
        }

    }

}
