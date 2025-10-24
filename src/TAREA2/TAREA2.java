package TAREA2;

import java.util.Properties;
/*
Revisa la documentación de las clases System y Runtime para hacer un programa que al ejecutarse muestre:

La memoria total, la memoria libre y la memoria en uso expresados en MiB.
El número de procesadores disponibles para la JVM.
Las propiedades de la clase System y sus valores.
 */

public class TAREA2 {
    public static void main(String[] args) {

                // Obtener instancia de Runtime
                Runtime runtime = Runtime.getRuntime();

                // 1. Memoria total, libre y en uso (en MiB)
                long memoriaTotal = runtime.totalMemory() / (1024 * 1024);
                long memoriaLibre = runtime.freeMemory() / (1024 * 1024);
                long memoriaEnUso = memoriaTotal - memoriaLibre;

                System.out.println("Memoria total: " + memoriaTotal + " MiB");
                System.out.println("Memoria libre: " + memoriaLibre + " MiB");
                System.out.println("Memoria en uso: " + memoriaEnUso + " MiB");

                // 2. Número de procesadores disponibles
                int procesadores = runtime.availableProcessors();
                System.out.println("Procesadores disponibles para la JVM: " + procesadores);

                // 3. Propiedades del sistema
                System.out.println("\nPropiedades del sistema:");
                Properties props = System.getProperties();
                props.forEach((clave, valor) -> System.out.println(clave + ": " + valor));
            }
        }
