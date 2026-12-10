package Tema3.EjerciciosEnClaseTema3;
import java.util.Scanner;
import java.util.Arrays;
public class Debug {
    public static void main(String[]args){

        int[][] m = {{1, 2, 3}, {4}, {5, 6}};
        for (int f = 0; f < m.length; f++) {
            int[] fila = m[f];
            int suma = 0;
            for (int c = 0; c < fila.length; c++) {
                suma += fila[c];    // punto de ruptura aquí
            }
            System.out.println("Fila " + f + ": " + suma);
        }
        assert m[0].length==3:"m.length incorrecto";

    }
}
