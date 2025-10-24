package TAREA14;

public class CajaTienda {

    public static double capital = 1000.0;//variable estatíca

    private static final int num_ingresos = 5000;
    private static final int num_extraccciones = 3000;
    private static final double cantidad_operacion = 10;

    //metodo sincronizado para hacer un ingreso
    //La palabra clave 'synchronized' asegura que solo un hilo
    //pueda ejecutar este método a la vez
    public static synchronized void ingresar() {

        double saldoActual = capital; // consultamos el saldo actual

        try {
            //esperamos 1 ms para simular el tiempo de la operación
            Thread.sleep(1);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // Actualizamos el saldo sumando 10€
        capital = saldoActual + cantidad_operacion;
    }

    // Método sincronizado para realizar una extracción.
    public static synchronized void extraer() {

        double saldoActual = capital; // consultamos el saldo actual

        try {
            //esperamos 1 ms para simular el tiempo de la operación
            Thread.sleep(1);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        //Actualizando el saldo restandole 10€
        capital = saldoActual - cantidad_operacion;
    }

    //Hilo que simula ingresos
    public static class HiloIngresos extends Thread {
        @Override
        public void run() {
            for (int i = 0; i < num_ingresos; i++) {
                CajaTienda.ingresar();
            }
        }
    }

    //Hilo que simula extracciones
    public static class HiloExtraccion extends Thread {
        @Override
        public void run() {
            for (int i = 0; i < num_extraccciones; i++) {
                CajaTienda.extraer();
            }
        }
    }
    public static void main(String[] args) {
            System.out.println("Capital inicial: " + capital + " €");

            //Lanzamos ambos hilos
            HiloIngresos ingresos = new HiloIngresos();
            HiloExtraccion extraccon = new HiloExtraccion();

            long inicio = System.currentTimeMillis();

            ingresos.start();
            extraccon.start();

            //esperamos a que terminen (join)
            try {
                ingresos.join();
                extraccon.join();
            } catch (InterruptedException e) {
                System.err.println("error");
            }
            long fin = System.currentTimeMillis();


            System.out.println("---RESULTADO---");
            System.out.println("Capital final: " + CajaTienda.capital);
            }
        }




