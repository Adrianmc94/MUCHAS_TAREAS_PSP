/*
Realiza un programa en java que ejecute tres hilos de forma concurrente. Uno de ellos debe sumar los números pares del 1 al 1923, otro los impares,
y otro, los que terminen en tres o en cuatro.
 */
package TAREA12;

public class tarea12 {
    public static void main(String[] args) {

        //Creamos el primer hilo para sumar los números pares
        Thread hiloPares = new Thread(new Runnable() {
            @Override
            public void run() {
                int suma = 0;
                for (int i = 0; i <= 1923; i++) {
                    //Comprobamos si el numero es par
                    if (i % 2 == 0) {
                        suma += i;
                    }
                }
                System.out.println("La suma total de los numeros pares es: " + suma);
            }
        });

        //Creamos el segundo hilo para los impares
        Thread hiloImpares = new Thread(new Runnable() {
            @Override
            public void run() {
                int suma = 0;
                for (int i = 0; i <= 1923; i++) {
                    if (i % 2 != 0) { //si el numero es impar
                        suma += i;
                    }
                }
                System.out.println("La suma de los nunmeros impares es: " + suma);
            }
        });
        //Creamos el tercer hilo para los numeros que terminen en tres o en cuatro
        Thread hiloTresCuatro = new Thread(new Runnable() {
            @Override
            public void run() {
                int suma = 0;
                for (int i = 0; i <= 1923; i++) {
                    int ultimaCifra = i % 10;
                    if (ultimaCifra == 3 || ultimaCifra == 4) {
                        suma += 1;
                    }
                }
                System.out.println("La suma de los numeros que acaban en 3 o en 4 es: " + suma);
            }
        });
        //Iniciamos los tres hilos
        hiloPares.start();
        hiloImpares.start();
        hiloTresCuatro.start();
        // Esperamos a que todos los hilos terminen antes de continuar
        try {
            hiloPares.join();// Espera a que termine hiloPares
            hiloImpares.join();// Espera a que termine hiloImpares
            hiloTresCuatro.join();// Espera a que termine hiloTerminadosEn3o4
        } catch (InterruptedException e) {
            e.printStackTrace(); // Muestra el error si ocurre una interrupción
        }
        // Mensaje final cuando todos los hilos han terminado
        System.out.println("Todos los hilos han terminado.");
    }
}

