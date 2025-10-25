package tp8.excepciones;

import java.util.Scanner;

public class ConversionCadena {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingrese un numero entero: ");
            String txt = sc.nextLine();
            int n = Integer.parseInt(txt);
            System.out.println("Ok, numero = " + n);
        } catch (NumberFormatException e) {
            System.out.println("Error: el texto no es un entero valido.");
        } finally {
            sc.close();
            System.out.println("Fin ConversionCadena.");
        }
    }
}
