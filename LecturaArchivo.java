package tp8.excepciones;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LecturaArchivo {
    public static void main(String[] args) {
        String ruta = "data.txt"; // crealo en la carpeta del proyecto
        Scanner reader = null;
        try {
            reader = new Scanner(new File(ruta));
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: archivo no encontrado -> " + ruta);
        } finally {
            if (reader != null) reader.close();
            System.out.println("Fin LecturaArchivo.");
        }
    }
}
