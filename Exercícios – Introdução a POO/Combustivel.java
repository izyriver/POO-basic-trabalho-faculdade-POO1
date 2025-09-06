import java.util.Scanner;

class BombaCombustivel {
    private String tipoCombustivel;
    private double valorLitro;
    private double quantidadeCombustivel;

    // Construtor
    public BombaCombustivel(String tipoCombustivel, double valorLitro, double quantidadeCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
        this.valorLitro = valorLitro;
        this.quantidadeCombustivel = quantidadeCombustivel;
    }

    // Método 1: abastecerPorValor
    public void abastecerPorValor(double valor) {
        double litros = valor / valorLitro;
        if (litros > quantidadeCombustivel) {
            System.out.println("ERRO: Combustível insuficiente na bomba.");
        } else {
            quantidadeCombustivel -= litros;
            System.out.printf("Abastecidos" + litros + "litros. Valor pago: R$" + valor);
        }
    }

    // Método 2: abastecerPorLitro
    public void abastecerPorLitro(double litros) {
        if (litros > quantidadeCombustivel) {
            System.out.println("ERRO: Combustível insuficiente na bomba.");
        } else {
            double valor = litros * valorLitro;
            quantidadeCombustivel -= litros;
            System.out.printf("Valor a pagar: R$" + valor + "por" + litros + "litros");
        }
    }

    // Método 3: alterarValor
    public void alterarValor(double novoValor) {
        valorLitro = novoValor;
        System.out.printf("Novo valor por litro: R$", valorLitro);
    }

    // Método 4: alterarCombustivel
    public void alterarCombustivel(String novoTipo) {
        tipoCombustivel = novoTipo;
        System.out.println("Tipo de combustível alterado para: " + tipoCombustivel);
    }

    // Método 5: alterarQuantidadeCombustivel
    public void alterarQuantidadeCombustivel(double novaQuantidade) {
        quantidadeCombustivel = novaQuantidade;
        System.out.printf("Quantidade total de combustível na bomba:", quantidadeCombustivel, "litros");
    }

    // Método para exibir informações da bomba
    public void exibirInformacoes() {
        System.out.println("Informações da Bomba");
        System.out.println("Tipo de Combustível: " + tipoCombustivel);
        System.out.printf("Valor por Litro: R$", valorLitro);
        System.out.printf("Quantidade Disponível:", quantidadeCombustivel, "litros");
  
    }
}

public class Combustivel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Criando a bomba com valores iniciais
        BombaCombustivel bomba = new BombaCombustivel("Gasolina", 5.99, 500.0);

        int opcao;
        do {
            System.out.println("MENU BOMBA DE COMBUSTÍVEL");
            System.out.println("1. Abastecer por valor");
            System.out.println("2. Abastecer por litro");
            System.out.println("3. Alterar valor do litro");
            System.out.println("4. Alterar tipo de combustível");
            System.out.println("5. Alterar quantidade de combustível");
            System.out.println("6. Ver informações da bomba");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Informe o valor (R$): ");
                    double valor = sc.nextDouble();
                    bomba.abastecerPorValor(valor);
                    break;
                case 2:
                    System.out.print("Informe os litros: ");
                    double litros = sc.nextDouble();
                    bomba.abastecerPorLitro(litros);
                    break;
                case 3:
                    System.out.print("Novo valor por litro (R$): ");
                    double novoValor = sc.nextDouble();
                    bomba.alterarValor(novoValor);
                    break;
                case 4:
                    sc.nextLine(); // limpar buffer
                    System.out.print("Novo tipo de combustível: ");
                    String novoTipo = sc.nextLine();
                    bomba.alterarCombustivel(novoTipo);
                    break;
                case 5:
                    System.out.print("Nova quantidade de combustível (litros): ");
                    double novaQuantidade = sc.nextDouble();
                    bomba.alterarQuantidadeCombustivel(novaQuantidade);
                    break;
                case 6:
                    bomba.exibirInformacoes();
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
