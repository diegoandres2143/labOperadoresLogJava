package clase2;
import java.util.Scanner;

public class comparadorEvento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("¡Vamos a saber algunos criterios del evento!");

        System.out.println("Usuario #1, por favor ingresa tu edad: ");
        int edad = scanner.nextInt();

        System.out.println("Usuario #2, por favor ingresa tu edad: ");
        int edad1 = scanner.nextInt();

        if (edad1 == edad && edad > 18) {
            System.out.println("Ambos usuarios son mayores de 18 años");
        }
        if (edad1 == edad && edad < 30) {
            System.out.println("Ambos usuarios son menores de 30 años");
        }
        if (edad1 > 50 || edad > 50) {
            System.out.println("Al menos uno de los usuarios es mayor de 50 años");
        }
    }
}
