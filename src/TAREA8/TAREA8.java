package TAREA8;

/*
Haz un programa que cree cuatro hilos y los ejecute de manera simultánea, pero que no
espere por la finalización de los mismos. Cada hilo representará a un profesor cuyo "nivel de cabreo"
aumenta en 1 por cada tarea que descubre que ha sido copiada y pegada de una IA.

Al crear cada hilo de profesor, se le debe pasar su nombre y su "límite de paciencia"
(el número máximo de trabajos a revisar). La ejecución debe resultar en que las quejas de
los cuatro hilos se mezclen en la consola.
 */
public class TAREA8 extends Thread {
    public static void main(String[] args) {

        //Creamos a los 4 profesores con distinto limite de paciencia
        Profesor p1 = new Profesor("Manolo", 10);
        Profesor p2 = new Profesor("Jaime", 1);
        Profesor p3 = new Profesor("David", 4);
        Profesor p4 = new Profesor("Marta", 6);

        //Tenemos que arrancar los hilos
        p1.start();
        p2.start();
        p3.start();
        p4.start();
    }
    //Clase Profesor que hereda de Thread
    //(cada objeto de esta clase es un hilo independiente)
    static class Profesor extends Thread {
        private String nombre;
        private int limite;
        private int cabreo = 0;

        //Creamos el constructor
        public Profesor(String nombre, int limite) {
            this.nombre = nombre;
            this.limite = limite; 
        }

        //Codigo que se ejecuta cuando hacemos .start
        public void run() {
            //bucle donde el profe revisa todos los trabajos hasta llegar al limite de paciencia
            for (int i = 1; i <= limite; i++) {
                cabreo++; //Con cada trabajo revisado aumenta el cabreo
                System.out.println("El profesor " + nombre + " a revisado los trabajos y tiene un cabreo de nivel: " + cabreo);
            }
        }
    }
}
