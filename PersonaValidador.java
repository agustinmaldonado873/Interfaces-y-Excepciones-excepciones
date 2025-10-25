package tp8.excepciones;

public class PersonaValidador {

    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad fuera de rango (0..120): " + edad);
        }
    }

    public static void main(String[] args) {
        try {
            validarEdad(25);
            System.out.println("Edad valida.");
            validarEdad(-5); // dispara excepcion
            System.out.println("Esto no se imprime.");
        } catch (EdadInvalidaException e) {
            System.out.println("Capturada: " + e.getMessage());
        } finally {
            System.out.println("Fin PersonaValidador.");
        }
    }
}

