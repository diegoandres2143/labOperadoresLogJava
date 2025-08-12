package clase2;
import java.util.Scanner;

public class calculadoraIMC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("¡Vamos a calcular tu IMC!");
        System.out.println("Ingrese su peso en Kg: ");
        float peso = scanner.nextFloat();

        System.out.println("Ingrese su altura en metros: ");
        float altura = scanner.nextFloat();

        float imc = (peso/(altura * altura));

        System.out.println("Su IMC corresponde a: " + imc);
    }
}
