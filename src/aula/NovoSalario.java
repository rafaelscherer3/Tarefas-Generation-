package aula;

import java.util.Scanner;

public class NovoSalario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        float salario, abono, soma;

        System.out.print("Salario: ");
        salario = scanner.nextFloat();

        System.out.print("Abono: ");
        abono = scanner.nextFloat();

        soma = (salario + abono );

        System.out.printf("Novo salario: %.1f", soma);

        scanner.close();
    }
}