package TAREA3;/*
Crea un programa en Java que permita al usuario, desde la línea de comandos, abrir un archivo existente o crear uno nuevo utilizando un editor de texto sencillo disponible en el sistema (por ejemplo: gnome-text-editor, gedit, notepad, etc.).
El usuario deberá introducir por teclado el nombre del archivo o su ruta completa (incluyendo la extensión).
Si el archivo no existe, el editor deberá permitir su creación.
 */
import java.io.IOException;
import java.util.Scanner;

public class TAREA3 {
    public static void main(String[] args) throws IOException {

        //Declaramos el scanner llamado sc
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el nombre del archivo o su ruta completa: ");
        String nombreArchivo = sc.nextLine(); //aquí guardamos la ruta que nos dio el usuario
        sc.close();

        //Creamos el proceso que ejecuta el editor de texto indicado, y le pasamos el nombre del archivo/ruta como argumento
        ProcessBuilder proceso = new ProcessBuilder("notepad.exea", nombreArchivo);
        proceso.start();//iniciamos el proceso

        //Si el archino no existe, nos permitirá crearlo.
    }
}