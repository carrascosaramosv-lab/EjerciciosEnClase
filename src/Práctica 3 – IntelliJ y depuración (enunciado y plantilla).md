# Práctica 3 – IntelliJ y depuración

Dec 11, 2026 · @Emilio

## Qué vas a hacer y cómo se evalúa

Tienes 60 minutos para crear un proyecto en IntelliJ, configurarlo, depurar un programa con errores y usar aserciones. Ya sabes lo importantes que son estas herramientas y que las vas a usar durante todo curso. Dominarlas ahora te ahorrará mucho tiempo después.

| Criterio | Qué demuestras | Bloque | Tiempo |
| --- | --- | --- | --- |
| 1.c Se han creado proyectos de desarrollo de aplicaciones | Sabes crear y organizar un proyecto | 1 | 8 min |
| 1.b Se han utilizado entornos integrados de desarrollo | Sabes configurar el IDE y aprovecharlo | 2 | 15 min |
| 3.g Se han probado y depurado los programas | Sabes localizar y corregir errores con el depurador | 3 | 20 min |
| 3.h Se han utilizado aserciones para la detección y corrección de errores durante la fase de desarrollo | Sabes activarlas y usarlas | 4 | 7 min |
| Entrega | Rellenar la plantilla final y subirla a Moodle | — | 10 min |

### Normas

- `n` es tu número de puesto (11, 12, 13, 14, 21, 22... hasta 54). Lo vas a usar en el nombre del proyecto, en el código y en los resultados. Tus valores son distintos de los de tus compañeros.
- Intenta hacerlo todo por ti mismo, pero si necesitas ayuda puedes usar apuntes, documentación e internet. Si usas IA, pide pistas, no soluciones, y pon los prompts en tu entrega.
- No se evalúa que consigas los pasos, sino que entiendas lo que haces. Las preguntas de la plantilla comprueban que sabes explicarlo.
- Todas las capturas son de pantalla completa, sin recortar. En ellas se tiene que ver el nombre de tu proyecto (`NombreA_n`) en la barra de título o en el panel *Project*. Una captura donde no se vea tu proyecto no cuenta.
- Es importante hacer los cálculos del bloque 3 con el depurador.&#32;

### Entrega

En la tarea de Moodle de esta práctica sube la plantilla rellenada (última sección) y tus capturas con los nombres `C1.png`, `C2.png`, etc., tal como indica la plantilla. Si has usado IA, copia en la plantilla los prompts que has escrito. Si algo falla en tu equipo (por ejemplo, un plugin que no se instala), haz una captura del error, explícalo en la plantilla y sigue con el resto.

## Bloque 1 · Crear el proyecto (criterio 1.c, 8 min)

1. Ve a *File → New → Project*. Elige Java y ponle de nombre `NombreA_n`: tu nombre, la primera letra de tu primer apellido, un guion bajo y tu número de puesto, sin tildes ni espacios (por ejemplo, `Emilio``C``_23`). Elige sistema de construcción IntelliJ y un JDK instalado. **Captura C1:** el asistente completo, antes de pulsar *Create*.
2. Dentro de `src` crea el paquete `es.dam.p3` y en él la clase `Practica3`. **Captura C2:** el panel *Project* con tu proyecto, el paquete y la clase desplegados.
3. Pega el código siguiente en `Practica3`. Conserva la línea `package` que ha creado IntelliJ (no la borres) y escribe tu número de puesto en la variable `puesto`. El programa tiene errores a propósito: los vas a encontrar en el bloque 3, así que no los corrijas todavía.

```java
import java.util.Arrays;

public class Practica3 {

    public static void main(String[] args) {
        // Escribe aquí tu número de puesto
        int puesto = 0;

        // Datos
        int[] datos = new int[30];
        int x = puesto;
        for (int i = 0; i < datos.length; i++) {
            x = (x * 31 + 17) % 97;
            datos[i] = x + 1;
        }
        System.out.println("Datos:     " + Arrays.toString(datos));

        // Acumulado
        int acum = 0;
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] % 2 == 0) {
                acum += datos[i];
            } else {
                acum -= 1;
            }
        }
        System.out.println("Acumulado: " + acum);

        // Máximo
        int max = datos[0];
        for (int i = 1; i < datos.length; i++) {
            if (datos[i] > max) {
                max = datos[i];
            }
        }
        System.out.println("Máximo:    " + max);

        // Mínimo
        int min = 0;
        for (int i = 0; i < datos.length; i++) {
            if (datos[i] < min) {
                min = datos[i];
            }
        }
        System.out.println("Mínimo:    " + min);

        // Ordenación
        int[] ordenados = datos;
        for (int i = 0; i < ordenados.length - 1; i++) {
            for (int j = 0; j < ordenados.length - i; j++) {
                if (ordenados[j] > ordenados[j + 1]) {
                    int aux = ordenados[j];
                    ordenados[j] = ordenados[j + 1];
                    ordenados[j + 1] = aux;
                }
            }
        }
        System.out.println("Ordenados: " + Arrays.toString(ordenados));
        System.out.println("Original:  " + Arrays.toString(datos));

        // Media
        int suma = 0;
        for (int v : datos) {
            suma += v;
        }
        double media = suma / datos.length;
        System.out.println("Media:     " + media);

        // Lectura
        String[] texto = {"12", "7", "x3", "25"};
        int total = 0;
        for (String t : texto) {
            try {
                total += Integer.parseInt(t);
            } catch (NumberFormatException e) {
                System.out.println("Valor no válido: " + t);
            }
        }
        System.out.println("Total:     " + total);
    }
}
```

## Bloque 2 · Configurar y aprovechar el IDE (criterio 1.b, 15 min)

1. **Fuente.** Abre *Settings* (Ctrl+Alt+S) → *Editor → Font*. Elige una fuente monoespaciada de tamaño 15.

   **Captura C3:** el editor con tu código y ese tamaño aplicado, llevando a un lado la ventana de ajustes para que se vea el ajuste que has cambiado.
2. **Plugin PlantUML.** En *Settings → Plugins → Marketplace* busca *PlantUML *e instala el que se llama *plantuml4idea* (reinicia el IDE si lo pide). Crea un archivo con *File → New → PlantUML File*; el nombre `diagrama` sirve. IntelliJ genera un diagrama por defecto. **Captura C4:** el archivo `.puml` junto con la vista previa del diagrama. Si el diagrama no se ve, lee el mensaje que muestra el panel: normalmente indica qué falta.
3. **Live template.** En *Settings → Editor → Live Templates* crea un grupo `p3` y dentro una plantilla cuya abreviatura sea `arr`. Pulsa *Define* y márcala como aplicable a Java. Usa este texto:

   ```java
   for (int i = 0; i < $ARRAY$.length; i++) {
       System.out.println($ARRAY$[i]);
   }
   ```

   **Captura C5:** la pantalla de edición de la plantilla, con su abreviatura y su texto. Después, al final de `main`, escribe tu abreviatura y Tab; como valor de `ARRAY` indica `datos`. Comprueba que se genera el bucle y bórralo para que no ensucie la salida.
4. **Refactor.** En la sección *Media*, renombra la variable `suma` a `sumaTotal` con *Refactor → Rename* (Shift+F6), sin editar a mano. **Captura C6:** la sección *Media* con la variable mientras la estás renombrando en todas sus apariciones.

## Bloque 3 · Probar y depurar (criterio 3.g, 20 min)

El programa de `Practica3` no hace lo que debe hasta que corrijas sus errores. Los encuentras con la consola y con el depurador.

1. Ejecuta el programa con *Run*. **Captura C7:** la consola con la excepción completa. Localiza la línea y la causa, y corrígela.
2. Cuando el programa llegue al final, compara las líneas `Original` y `Ordenados`. `Original` debería mantener el orden de `Datos`. Averigua con el depurador por qué no lo hace. **Captura C8:** el depurador parado en un punto en el que se vean `datos` y `ordenados` en el panel *Variables*. Corrige el código.
3. Revisa con el depurador el resto de resultados que imprime el programa. Si alguno no es correcto, averigua por qué y corrígelo.
4. Calcula con el depurador estos dos valores con tus datos:
   - El valor de `acum` al entrar, antes de ejecutar su cuerpo, en la iteración i = 5 + (n mod 20) del bucle *Acumulado*. Ejemplo: si n = 23, el resto de dividir 23 entre 20 es 3 y i = 8. **Captura C9:** el depurador parado en esa iteración, con `i` y `acum` visibles en el panel *Variables*.
   - El menor valor de i con el que se entra en una iteración con `acum > 300`. **Captura C10:** el depurador parado en esa iteración, con `i` y `acum` visibles.
5. Al final de `main` hay una sección *Lectura* con un `try/catch`. Sin poner ningún punto de interrupción en las líneas del código, haz que el depurador se detenga justo cuando se lanza la excepción. **Captura C11:** el depurador parado ahí, con la excepción visible.
6. Anota también el `Acumulado` final, el `Mínimo` y la `Media` que imprime el programa ya corregido, y escribe todos los valores en la plantilla.

## Bloque 4 · Aserciones (criterio 3.h, 7 min)

Una aserción comprueba una condición mientras desarrollas. Si no se cumple, el programa se detiene con un `AssertionError`. Solo funciona si la JVM se ejecuta con la opción `-ea`.

1. Añade al final de `main` estas líneas, que calculan la media de un array vacío:

   ```java
   // Prueba con un array vacío
   int[] vacio = new int[0];
   int sumaVacio = 0;
   for (int v : vacio) {
       sumaVacio += v;
   }
   int mediaVacio = sumaVacio / vacio.length;
   System.out.println("Media vacío: " + mediaVacio);
   ```
2. Escribe dos aserciones con mensaje: una justo antes de la línea `int mediaVacio = ...` (el array debe tener al menos un elemento) y otra justo después de la línea `double media = ...` de la sección *Media* (la media debe estar entre 1 y 100).
3. Ejecuta con `-ea`. Comprueba en *Run → Edit Configurations* que la configuración `Practica3` lo tiene en *VM options*; la plantilla general debería ponerlo, y si no, añádelo. **Captura C12:** la consola con el `AssertionError`. **Captura C13:** la configuración con `-ea` visible.
4. Quita `-ea` de la configuración y ejecuta otra vez, sin tocar el código. **Captura C14:** la consola con el error que aparece ahora.

## Plantilla de entrega

Copia esta sección en un documento, rellénala y súbela a Moodle junto con las capturas. Las respuestas deben ser breves, de una a tres líneas, y con tus propias palabras.

| Campo | Tu respuesta |
| --- | --- |
| Nombre y apellidos |Víctor Carrascosa Ramos  |
| Número de puesto n |  32|
| Nombre del proyecto |  victorC_32|
| Prompts de IA que has escrito (si has usado IA) |  |

### Capturas

| Captura | Qué debe verse |
| --- | --- |
| C1 | El asistente de nuevo proyecto completo, antes de pulsar *Create* |
| C2 | El panel *Project* con tu proyecto, el paquete es.dam.p3 y la clase `Practica3` dentro de `src` |
| C3 | El editor con tu código y la fuente de tamaño 15 |
| C4 | El archivo `.puml` con la vista previa del diagrama |
| C5 | La edición del live template, con la abreviatura `arr` + n y su texto |
| C6 | La sección *Media* con la variable `sumaTotal` en todas sus apariciones |
| C7 | La consola con la excepción completa del primer error |
| C8 | El depurador con `datos` y `ordenados` visibles en el panel *Variables* |
| C9 | El depurador en la iteración i = 5 + (n mod 20) del bucle *Acumulado*, con `i` y `acum` visibles |
| C11 | El depurador detenido en la excepción de la sección Lectura, con la excepción visible |
| C10 | El depurador en la primera iteración con `acum > 300`, con `i` y `acum` visibles |
| C12 | La consola con el `AssertionError` |
| C13 | La configuración de ejecución con `-ea` en *VM options* |
| C14 | La consola sin `-ea` con el error que aparece |

### Valores

| Dato | Tu valor |
| --- | --- |
| `acum` al entrar en la iteración i = 5 + (n mod 20) |  121|
| Menor i con el que se entra en una iteración con `acum > 300` |  13|
| `Acumulado` final impreso por el programa corregido | 846 |
| `Mínimo` impreso por el programa corregido | 3 |
| `Media` impresa por el programa corregido |  52.6|

### Preguntas

| N.º | Pregunta | Tu respuesta |
| --- | --- | --- |
| P1 | ¿Qué es el JDK y cuál has elegido? |  |
| P2 | ¿Qué hace tu live template y en qué se diferencia de copiar y pegar un bucle? Al renombrar `suma`, ¿qué otras líneas cambió el IDE? |  |
| P3 | ¿Qué excepción apareció, en qué línea y por qué? ¿Cómo la has corregido? |  |
| P4 | ¿Qué errores has encontrado además del primero? Explica qué causaba cada uno y cómo lo has detectado |  |
| P5 | Explica cómo has encontrado el primer i con `acum > 300` y por qué has elegido ese método |  |
| P6 | ¿Para qué sirve una aserción y qué te aporta como programador mientras desarrollas? ¿Qué pasa con ella cuando el programa se ejecuta sin -ea? |  |
| P7 | (Opcional) Una opción o plugin del IDE que hayas cambiado o instalado por iniciativa propia, y por qué |  |
