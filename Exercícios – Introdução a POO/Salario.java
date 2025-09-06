//Faça um Programa que pergunte quanto você ganha por hora e o número de horas trabalhadas no 
//mês. Calcule e mostre o total do seu salário no referido mês, sabendo-se que são descontados 
//11% para o Imposto de Renda, 8% para o INSS e 5% para o sindicato, faça um programa que 
//nos dê:
//- Salário bruto.
//- Quanto pagou ao INSS.
//- Quanto pagou ao sindicato.
//- O salário líquido.
//Calcule os descontos e o salário líquido, conforme a tabela abaixo:
//+ Salário Bruto : R$
//- IR (11%) : R$
//- INSS (8%) : R$
//- Sindicato ( 5%) : R$
//= Salário Liquido : R$
//Obs.: Salário Bruto - Descontos = Salário Líquido Utilize métodos para calcular cada um dos descontos, o total de descontos e o salário líquido.

import java.util.Scanner;

public class Salario {

    // Método para calcular o salário bruto
    public static double calcularSalarioBruto(double valorHora, double horasMes) {
        return valorHora * horasMes;
    }

    // Método para calcular desconto do IR (11%)
    public static double calcularIR(double salarioBruto) {
        return salarioBruto * 0.11;
    }

    // Método para calcular desconto do INSS (8%)
    public static double calcularINSS(double salarioBruto) {
        return salarioBruto * 0.08;
    }

    // Método para calcular desconto do Sindicato (5%)
    public static double calcularSindicato(double salarioBruto) {
        return salarioBruto * 0.05;
    }

    // Método para calcular total de descontos
    public static double calcularTotalDescontos(double ir, double inss, double sindicato) {
        return ir + inss + sindicato;
    }

    // Método para calcular salário líquido
    public static double calcularSalarioLiquido(double salarioBruto, double totalDescontos) {
        return salarioBruto - totalDescontos;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada do usuário
        System.out.print("Digite quanto você ganha por hora: R$ ");
        double valorHora = scanner.nextDouble();

        System.out.print("Digite o número de horas trabalhadas no mês: ");
        double horasMes = scanner.nextDouble();

        // Cálculos
        double salarioBruto = calcularSalarioBruto(valorHora, horasMes);
        double ir = calcularIR(salarioBruto);
        double inss = calcularINSS(salarioBruto);
        double sindicato = calcularSindicato(salarioBruto);
        double totalDescontos = calcularTotalDescontos(ir, inss, sindicato);
        double salarioLiquido = calcularSalarioLiquido(salarioBruto, totalDescontos);

        // Saída formatada
        System.out.println("Demonstrativo de Pagamento");
        System.out.printf("+ Salário Bruto      : R$ %.2f", salarioBruto);
        System.out.printf("- IR (11%%)            : R$ %.2f", ir);
        System.out.printf("- INSS (8%%)          : R$ %.2f", inss);
        System.out.printf("- Sindicato (5%%)     : R$ %.2f", sindicato);
        System.out.printf("= Salário Líquido    : R$ %.2f", salarioLiquido);

        scanner.close();
    }
}
