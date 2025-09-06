//Faça um programa que mostre os números que constam no intervalo entre dois números que serão
// informados, se o usuário entrar com os valores em ordem inversa o programa deve fazer dar um
// aviso ao usuário que irá fazer a inversão.

import java.util.Scanner;

public class Intervalo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada dos dois números
        System.out.print("Digite o primeiro número: ");
        int numero1 = scanner.nextInt();

        System.out.print("Digite o segundo número: ");
        int numero2 = scanner.nextInt();

        // Verifica a ordem dos números
        if (numero1 > numero2) {
            System.out.println("Os números foram inseridos em ordem inversa. Invertendo os valores...");
            // Troca os valores
            int temp = numero1;
            numero1 = numero2;
            numero2 = temp;
        }

        // Exibe os números no intervalo
        System.out.println("Números no intervalo:");
        for (int i = numero1; i <= numero2; i++) {
            System.out.println(i);
        }

        scanner.close();
    }
}
