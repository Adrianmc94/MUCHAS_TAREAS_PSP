package TAREA6;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LANZADOR {
    public static int hacerPing(String host) {
        try {
            ProcessBuilder builder = new ProcessBuilder("ping", "-n", "4", host);
            Process proceso = builder.start();

            BufferedReader reader = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            BufferedWriter writer = new BufferedWriter(new FileWriter("ping_resultados.txt", true)); // modo append

            // Cabecera con IP y fecha/hora
            writer.write("Ping a: " + host + " | Fecha: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            writer.newLine();

            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
                writer.write(linea);
                writer.newLine();
            }
            writer.write("--------------------------------------------------");
            writer.newLine();
            writer.close();

            int codigoSalida = proceso.waitFor();
            return codigoSalida;
        } catch (Exception e) {
            System.out.println("Error al ejecutar el ping");
        }
        return -1;
    }
}
