//Crie uma classe que modele um quadrado:
//Atributos: Tamanho do lado
//Métodos: Mudar valor do Lado, Retornar valor do Lado e calcular Área;

public class Quadrado {
    // Atributo privado
    private double lado;

    // Construtor
    public Quadrado(double lado) {
        this.lado = lado;
    }

    // Método para mudar o valor do lado
    public void setLado(double novoLado) {
        this.lado = novoLado;
    }

    // Método para retornar o valor do lado
    public double getLado() {
        return this.lado;
    }

    // Método para calcular a área do quadrado
    public double calcularArea() {
        return this.lado * this.lado;
    }

    // Método main para testar a classe
    public static void main(String[] args) {
        Quadrado q = new Quadrado(5.0);

        System.out.println("Lado: " + q.getLado());
        System.out.println("Área: " + q.calcularArea());

        q.setLado(7.0);
        System.out.println("Novo lado: " + q.getLado());
        System.out.println("Nova área: " + q.calcularArea());
    }
}
