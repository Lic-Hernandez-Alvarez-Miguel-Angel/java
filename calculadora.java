import java.util.Scanner;

public class calculadora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Calculadora básica en Java");
        System.out.println("Operaciones disponibles: suma, resta, multiplicación, división");

        System.out.print("Ingresa el primer número: ");
        double a = scanner.nextDouble();

        System.out.print("Ingresa el segundo número: ");
        double b = scanner.nextDouble();

        System.out.print("Escribe la operación: ");
        String operacion = scanner.next().toLowerCase();

        double resultado;

        switch (operacion) {
            case "suma":
                resultado = a + b;
                break;
            case "resta":
                resultado = a - b;
                break;
            case "multiplicación":
            case "multiplicacion":
                resultado = a * b;
                break;
            case "división":
            case "division":
                if (b != 0) {
                    resultado = a / b;
                } else {
                    System.out.println("Error: No se puede dividir entre cero.");
                    return;
                }
                break;
            default:
                System.out.println("Operación no válida.");
                return;
        }

        System.out.println("Resultado: " + resultado);
        scanner.close();
    }
}
