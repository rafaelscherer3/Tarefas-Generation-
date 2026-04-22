package aula;

import java.util.Scanner;

public class calculo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        float numero1, numero2, numero3, numero4, diferenca;

        System.out.print("Numero 1: ");
        numero1 = scanner.nextFloat();

        System.out.print("numero 2: ");
        numero2 = scanner.nextFloat();

        System.out.print("numero 3: ");
        numero3 = scanner.nextFloat();

        System.out.print("numero 4: ");
        numero4 = scanner.nextFloat();

        diferenca = (numero1 * numero2 ) - (numero3 * numero4);

        System.out.printf("calculo: %.1f", diferenca);

        scanner.close();
    }
}