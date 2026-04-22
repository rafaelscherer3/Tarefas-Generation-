package aula;

import java.util.Scanner;

public class SalarioLiquido {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        float salario, abono, horax, desconto, soma;

        System.out.print("Salario Bruto: ");
        salario = scanner.nextFloat();

        System.out.print("Adicional Noturno: ");
        abono = scanner.nextFloat();

        System.out.print("Horas Extras: ");
        horax = scanner.nextFloat();
        
        System.out.print("Descontos: ");
        desconto = scanner.nextFloat();
        
        soma = (salario + abono + horax - desconto  );

        System.out.printf("Novo salario: %.1f", soma);

        scanner.close();
    }
}