//Crie uma classe que modele uma pessoa: Atributos: nome, idade, peso e altura Métodos: 
//Envelhercer, engordar, emagrecer, crescer. Obs: Por padrão a cada ano que nossa pessoa 
//envelhece e se a idade dela for menor que 21 anos ela deve crescer 0,5 cm por ano.

public class Pessoa {
    // Atributos
    private String nome;
    private int idade;
    private double peso;   // em kg
    private double altura; // em metros

    // Construtor
    public Pessoa(String nome, int idade, double peso, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
    }

    // Método envelhecer
    public void envelhecer() {
        idade++;
        if (idade < 21) {
            crescer(0.005); // 0.5 cm = 0.005 m
        }
    }

    // Método engordar
    public void engordar(double kg) {
        peso += kg;
    }

    // Método emagrecer
    public void emagrecer(double kg) {
        peso -= kg;
        if (peso < 0) peso = 0; // evita peso negativo
    }

    // Método crescer
    public void crescer(double metros) {
        altura += metros;
    }

    // Método para exibir os dados da pessoa
    public void exibirDados() {
        System.out.printf("Nome:" + nome + "Idade:" + idade + "Peso:" + peso + "Altura:" + altura);
    }
}
