import java.util.Scanner;

public class TasasInteres {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese la tasa efectiva anual (%): ");
        double tasaEA = entrada.nextDouble();

        // Convertir porcentaje a decimal
        double tasaDecimal = tasaEA / 100;

        // Convertir EA a mensual vencida
        double tasaMV = Math.pow(1 + tasaDecimal, 1.0 / 12) - 1;

        // Convertir nuevamente a porcentaje
        double resultado = tasaMV * 100;

        System.out.printf("Tasa mensual vencida: %.2f%%%n", resultado);

        entrada.close();
    }
}