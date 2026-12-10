////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
HAZ UN VECTOR Y ORDENALO
 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


package Tema3.EjerciciosEnClaseTema3;
import java.util.Arrays;
public class OrdenacionClase {
    public static void main(String[]args){

        int[] n = {3,5,7,98,-69,0,1458,45,9,66,57};
        for(int j = 0; j<n.length-1;j++) {
            for (int i = 0; i < n.length - 1 - j; i++) {
                if (n[i] > n[i + 1]) {
                    int aux = n[i];
                    n[i] = n[i + 1];
                    n[i + 1] = aux;
                }
            }
        }
        System.out.print(Arrays.toString(n));
    }

}
