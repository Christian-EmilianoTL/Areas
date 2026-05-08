import java.util.Scanner;

public class Areas {

    public static double calcularAreaCirculo(double radio) {
        return 3.1416 * radio * radio;
    }

    public static double calcularAreaTriangulo(double base, double altura) {
        return (base * altura) / 2;
    }

    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura;
    }

    public static void main(String[] args) {

        Scanner cs = new Scanner(System.in);

        double radio, base, altura;

        // Círculo
        System.out.print("Ingresa el radio del círculo: ");
        radio = cs.nextDouble();

        System.out.println("Área del círculo: " + calcularAreaCirculo(radio));

        // Triángulo
        System.out.print("\nIngresa la base del triángulo: ");
        base = cs.nextDouble();

        System.out.print("Ingresa la altura del triángulo: ");
        altura = cs.nextDouble();

        System.out.println("Área del triángulo: " + calcularAreaTriangulo(base, altura));

        // Rectángulo
        System.out.print("\nIngresa la base del rectángulo: ");
        base = cs.nextDouble();

        System.out.print("Ingresa la altura del rectángulo: ");
        altura = cs.nextDouble();

        System.out.println("Área del rectángulo: " + calcularAreaRectangulo(base, altura));

        cs.close();
    }
}