//O cardápio de uma lanchonete é o seguinte:
//Especificação Código Preço
//Cachorro Quente 100 R$ 1,20
//Bauru Simples 101 R$ 1,30
//Bauru com ovo 102 R$ 1,50
//Hambúrguer 103 R$ 1,20
//Cheeseburguer 104 R$ 1,30
//Refrigerante 105 R$ 1,00
//Faça um programa que leia o código dos itens pedidos e as quantidades desejadas. Calcule 
//e mostre o valor a ser pago por item (preço * quantidade) e o total geral do pedido. 
//Considere que o cliente deve informar quando o pedido deve ser encerrado.

import java.util.Scanner;

public class Cardapio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double totalGeral = 0;
        int codigo;
        int quantidade;

        System.out.println(" Cardápio ");
        System.out.println("100 - Cachorro Quente - R$ 1,20");
        System.out.println("101 - Bauru Simples - R$ 1,30");
        System.out.println("102 - Bauru com Ovo - R$ 1,50");
        System.out.println("103 - Hambúrguer - R$ 1,20");
        System.out.println("104 - Cheeseburguer - R$ 1,30");
        System.out.println("105 - Refrigerante - R$ 1,00");
        System.out.println("Digite 0 para encerrar o pedido.");
        System.out.println();

        while (true) {
            System.out.print("Digite o código do item (ou 0 para encerrar): ");
            codigo = scanner.nextInt();

            if (codigo == 0) {
                break;
            }

            System.out.print("Digite a quantidade desejada: ");
            quantidade = scanner.nextInt();

            double preco = 0;
            String nome = "";

            switch (codigo) {
                case 100:
                    preco = 1.20;
                    nome = "Cachorro Quente";
                    break;
                case 101:
                    preco = 1.30;
                    nome = "Bauru Simples";
                    break;
                case 102:
                    preco = 1.50;
                    nome = "Bauru com Ovo";
                    break;
                case 103:
                    preco = 1.20;
                    nome = "Hambúrguer";
                    break;
                case 104:
                    preco = 1.30;
                    nome = "Cheeseburguer";
                    break;
                case 105:
                    preco = 1.00;
                    nome = "Refrigerante";
                    break;
                default:
                    System.out.println("Código inválido. Tente novamente.");
                    continue; // volta para o início do loop
            }

            double totalItem = preco * quantidade;
            totalGeral += totalItem;

            System.out.printf("" + quantidade, nome, totalItem);
        }

        System.out.printf("Total a pagar: R$", totalGeral);
        scanner.close();
    }
}
