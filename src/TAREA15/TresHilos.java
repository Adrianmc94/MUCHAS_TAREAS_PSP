package TAREA15;

import java.util.Random;

public class TresHilos extends Thread {

    private final String nombreHilo;
    private final Thread hiloAnterior; // Referencia al hilo que debe terminar primero

    //definimos el contructor
    public TresHilos (String nombre, Thread hiloAnterior){
        super(nombre); //asignamos un nombre al hilo
        this.nombreHilo = nombre;
        this.hiloAnterior = hiloAnterior;
    }
    //definimos run, que en el es lo q hará el hilo cuando se inicie
    @Override
    public void run(){

        //logica de la espera:
        if (hiloAnterior != null){
            try {
                System.out.println(nombreHilo + "esperando a que " + hiloAnterior.getName() + "finalice.");
            } catch (Exception e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        // el hilo empieza a ejecutarse
        System.out.println(nombreHilo + "empieza a ejecutarse");
        Random random = new Random();

        // tarea de escribir 8 veces e introducir el bloqueo
        for (int i = 0; i <= 8; i++){
            System.out.println("Nombre del hilo: " + nombreHilo + " y su iteración: " + i);

        }
        //bloqueo durante un tiempo
        try {
            //bloqueo de 100 a 200 ms
            int Bloqueo = random.nextInt(101) + 100;
            Thread.sleep(Bloqueo);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        //creamos los tres hilos
        TresHilos h3 = new TresHilos("Hilo 3", null);

        TresHilos h2 = new TresHilos("Hilo 2", h3);

        TresHilos h1 = new TresHilos("Hilo 1", h2);

        //ejecutamos los hilos

        h1.start();
        h2.start();
        h3.start();

        //el progama principal espera a que el ultimo hilo(h1) termine
        // como h1 espero a h2, h2 esperara a h3
        try {
            h1.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }


    }



}
