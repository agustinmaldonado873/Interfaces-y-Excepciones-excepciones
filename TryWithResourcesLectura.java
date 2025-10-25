package tp8.excepciones;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcesLectura {
    public static void main(String[] args) {
        String ruta = "data.txt"; // usa el mismo archivo del ejercicio 3
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error IO: " + e.getMessage());
        } finally {
            System.out.println("Fin TryWithResourcesLectura.");
        }
    }
}
