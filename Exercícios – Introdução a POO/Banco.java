public class Banco {
    // Atributos
    private String numeroConta;
    private String nomeTitular;
    private double saldo;

    // Construtor
    public Banco(String numeroConta, String nomeTitular, double saldoInicial) {
        if (numeroConta == null || numeroConta.isEmpty()) {
            throw new IllegalArgumentException("Número da conta não pode ser vazio.");
        }
        if (nomeTitular == null || nomeTitular.isEmpty()) {
            throw new IllegalArgumentException("Nome do titular não pode ser vazio.");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo inicial não pode ser negativo.");
        }

        this.numeroConta = numeroConta;
        this.nomeTitular = nomeTitular;
        this.saldo = saldoInicial;
    }

    // Método para alterar o nome do titular
    public void alterarNome(String novoNome) {
        if (novoNome == null || novoNome.trim().isEmpty()) {
            System.out.println("Nome inválido.");
            return;
        }
        this.nomeTitular = novoNome;
        System.out.println("Nome alterado com sucesso.");
    }

    // Método para depósito
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito inválido.");
            return;
        }
        this.saldo += valor;
        System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
    }

    // Método para saque
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque inválido.");
            return;
        }
        if (valor > saldo) {
            System.out.println("Saldo insuficiente para saque.");
            return;
        }
        this.saldo -= valor;
        System.out.println("Saque de R$" + valor + " realizado com sucesso.");
    }

    // Método para exibir informações da conta
    public void exibirConta() {
        System.out.println("Número da Conta: " + numeroConta);
        System.out.println("Titular: " + nomeTitular);
        System.out.println("Saldo: R$" + saldo);
    }

    // Getters (caso precise acessar os dados diretamente)
    public String getNumeroConta() {
        return numeroConta;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public double getSaldo() {
        return saldo;
    }
}
