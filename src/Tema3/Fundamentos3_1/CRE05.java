////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/*
Define un array de 10 caracteres con nombre simbolo. Asigna valores a los elementos según la tabla siguiente y
 muestra el contenido de todos los elementos. ¿Qué se ve en las posiciones que no has inicializado?
Posición 0: 'a' · posición 1: 'x' · posición 4: '@' · posición 6: ' ' (espacio) · posición 7: '+' · posición 8: 'Q'.

 */
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


package Tema3.Fundamentos3_1;
import java.util.Arrays;
public class CRE05 {
    public static void main(String[]args){

        char[] simb = new char[10];
        simb[0]='a';
        simb[1]='x';
        simb[4]='@';
        simb[6]=' ';
        simb[7]='+';
        simb[8]='Q';

        System.out.println(Arrays.toString(simb));
        //sale un símbolo "vacío".



    }
}
