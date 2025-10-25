package tp8.excepciones;

import java.util.Scanner;

public class DivisionSegura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingrese numerador: ");
            int a = sc.nextInt();
            System.out.print("Ingrese denominador: ");
            int b = sc.nextInt();

            int r = a / b;
            System.out.println("Resultado: " + r);
        } catch (ArithmeticException e) {
            System.out.println("Error: division por cero no permitida.");
        } finally {
            sc.close();
            System.out.println("Fin DivisionSegura.");
        }
    }
}
