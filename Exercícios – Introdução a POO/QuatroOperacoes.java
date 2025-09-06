//Faça um programa que tenha uma função para calcular as quatro operações básicas de 2 números;

import java.util.Scanner;

public class QuatroOperacoes {

    // Função para adição
    public static double somar(double a, double b) {
        return a + b;
    }

    // Função para subtração
    public static double subtrair(double a, double b) {
        return a - b;
    }

    // Função para multiplicação
    public static double multiplicar(double a, double b) {
        return a * b;
    }

    // Função para divisão
    public static double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Erro: divisão por zero!");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada dos números
        System.out.print("Digite o primeiro número: ");
        double num1 = scanner.nextDouble();

        System.out.print("Digite o segundo número: ");
        double num2 = scanner.nextDouble();

        // Realiza as operações
        System.out.println("Resultados:");
        System.out.println("Soma: " + somar(num1, num2));
        System.out.println("Subtração: " + subtrair(num1, num2));
        System.out.println("Multiplicação: " + multiplicar(num1, num2));
        System.out.println("Divisão: " + dividir(num1, num2));

        scanner.close();
    }
}
