package TAREA13;

import com.sun.tools.javac.Main;
import java.util.Random;

public class CUATRO_HILOS extends Thread{
    private Random random = new Random(); //atributos

    //definimos el constructor
    public CUATRO_HILOS (String nombre, int prioridad){
        super(nombre); //asignamos un nombre al hilo
        this.setPriority(prioridad); //asignamos prioridad al hilo
    }
    //definimos run, que en el es lo q hará el hilo cuando se inicie
    @Override
    public void run(){
        for (int i = 0; i <= 10; i++){
            System.out.println("Nombre del hilo: " + getName() + " iteración: " + i + " prioridad: " + getPriority());

            try {
                int tiempo = 1000 + random.nextInt(10000);
                Thread.sleep(tiempo);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
        //Clase principal donde creamos los 4 hilos:
        public static void main(String[] args) {

        //creamos los hilos
            CUATRO_HILOS hilo1 = new CUATRO_HILOS("Hilo-1", Thread.MIN_PRIORITY); //le ponemos prioridad minima
            CUATRO_HILOS hilo2 = new CUATRO_HILOS("hilo-2", Thread.MAX_PRIORITY); //le ponemos prioridad maxima
            CUATRO_HILOS hilo3 = new CUATRO_HILOS("hilo-3", Thread.NORM_PRIORITY ); //prioridad normal
            CUATRO_HILOS hilo4 = new CUATRO_HILOS("hilo-4", Thread.NORM_PRIORITY ); //normal tb


            //iniciamos los hilos creados
            hilo1.start();
            hilo2.start();
            hilo3.start();
            hilo4.start();

            System.out.println("Todos los hilos iniciados");
        }
}

