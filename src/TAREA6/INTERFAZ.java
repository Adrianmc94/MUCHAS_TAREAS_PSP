package TAREA6;

import java.util.Scanner;

public class INTERFAZ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String entrada;

        System.out.println("Introduce una IP para hacer ping, o escribe 'salir' para terminar: ");

        //Declaramos un bucle infinito hasta que el usuario eliga salir del programa
            while (true) {
                System.out.println("> ");
                entrada = sc.nextLine();

                if (entrada.equalsIgnoreCase("salir")) {
                    System.out.println("saliendo del programa...");
                    break;
                }
                //sino se escribe 'salir' llamaremos al metodo de la otra clase
                //este metodo ejecuta el ping y devulve el codigo de salida del proceso
                int codigoSalida = LANZADOR.hacerPing(entrada);
                    System.out.println("Codigo de salida: " + codigoSalida);
            }
        sc.close();
    }
}
