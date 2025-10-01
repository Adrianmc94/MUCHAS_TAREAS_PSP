/*
Crea un programa en Java que esté en bucle realizando lo siguiente:
1. Pide por consola al usuario un comando y sus parámetros a ejecutar (si fuese necesario) (Por ejemplo, ls, gnome-text-editor, open...)
2. Lanza el proceso y obtén el código de finalización del mismo.
3. Muestra el nombre del programa y el código de finalización del mismo.
El programa finaliza cuando un usuario introduce “salir” y devolverá un código de salida = 0. Prueba a introducir comandos y/o parámetros inexistentes y observa el código de finalización.
 */
import com.sun.tools.javac.Main;

import java.util.Scanner;

public class TAREA5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un comando, o escribe 'salir' para terminar del programa: ");
        String entrada = sc.nextLine().trim(); //guardamos el comando en la variable entrada y usamos .trim para que no borre los espacios en blanco

        if (entrada.equalsIgnoreCase("salir")){ //Si el usuario escribió salir salimos del programa
            System.out.println("SALIENDO DEL PROGRAMA");
            System.exit(0);
        }
        if (entrada.isEmpty()){
            System.out.println("No introdujiste ningún comando");
        }

        // si el comando es correcto vamos a separarlo por espacios para poder trabajar con el
        String[] partes = entrada.split(" ");

        try {
            //creamos un processBuilder con el comando que introdujo el usuario por la pantalla
            ProcessBuilder pb = new ProcessBuilder(partes);

            //ahora iniciamos el proceso
            Process proceso = pb.start();

            //El padre espera a que el proceso de su hijo termine de ejecutarse
            //para eso usamos el waitFor, sino el programa no esperaría y seguiría adelante
            int codigo = proceso.waitFor();

            //Mostramos el nombre del programa y el codigo de salida
            System.out.println("Programa: " + partes[0] + "codigo de salida: " + codigo);

        }
        catch (Exception e) {
            System.out.println("error al ejecutar el comando");
        }

    }
}
