package clase2;
import java.util.Scanner;

public class comparadorEdad {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("¡Vamos a saber quién es mayor!");
        System.out.println("Pepito, por favor ingresa tu edad: ");
        int peso = scanner.nextInt();

        System.out.println("Juan, por favor ingresa tu edad: ");
        int peso1 = scanner.nextInt();

        if (peso1 < peso) {
            System.out.println("Pepito es el mayor");
        }
        if (peso1 > peso) {
            System.out.println("Juan es el mayor");
        }
        if (peso1 == peso) {
            System.out.println("Ambos tienen la misma edad");
        }
    }
}
