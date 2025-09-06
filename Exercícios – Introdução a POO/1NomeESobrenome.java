//Faça um programa que peça ao usuário nome e sobrenome separadamente 
//e após junte-os com a mensagem “Seu nome completo é: Nome SobreNome”;

import java.util.Scanner;

public class 1NomeESobrenome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solicita o nome
        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();

        // Solicita o sobrenome
        System.out.print("Digite seu sobrenome: ");
        String sobrenome = scanner.nextLine();

        // Exibe o nome completo
        System.out.println("\nSeu nome completo é: " + nome + " " + sobrenome);

        scanner.close();
    }
}
