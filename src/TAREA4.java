import com.sun.tools.javac.Main;
import java.io.File;
import java.io.IOException;
/*
Crea un programa en Java que ejecute dir o ls en función del sistema operativo. Utiliza la clase System. Luego, que haga lo siguiente:
1. Muestra el directorio de trabajo y la propiedad user.dir por defecto.
2. Muestra el directorio de trabajo y la propiedad user.dir después de cambiar el valor de la propiedad user.dir a la carpeta home del usuario
3. Muestra el directorio de trabajo y la propiedad user.dir después de después de cambiar el directorio de trabajo al directorio temporal (c:/temp o /tmp).
 */
public class TAREA4 {
    public static void main(String[] args) {

        try {
                    // Detectar sistema operativo
                    String os = System.getProperty("os.name").toLowerCase();
                    String[] comando;
                    if (os.contains("win")) {
                        comando = new String[]{"cmd", "/c", "dir"}; // Windows
                    } else {
                        comando = new String[]{"ls"}; // Linux/Mac
                    }

                    // 1. Directorio inicial
                    System.out.println("Directorio inicial: " + System.getProperty("user.dir"));
                    new ProcessBuilder(comando).inheritIO().start().waitFor();

                    // 2. Cambiar a HOME
                    String home = System.getProperty("user.home");
                    System.setProperty("user.dir", home);
                    System.out.println("\nDirectorio HOME: " + System.getProperty("user.dir"));
                    new ProcessBuilder(comando).directory(new File(home)).inheritIO().start().waitFor();

                    // 3. Cambiar a TEMP
                    String temp = System.getProperty("java.io.tmpdir");
                    System.setProperty("user.dir", temp);
                    System.out.println("\nDirectorio TEMP: " + System.getProperty("user.dir"));
                    new ProcessBuilder(comando).directory(new File(temp)).inheritIO().start().waitFor();

                } catch (IOException | InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
