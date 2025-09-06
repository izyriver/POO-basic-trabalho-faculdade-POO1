//Faça um programa que simule um televisor criando-o como um objeto. O usuário deveria ser capaz
//de informar o número do canal e aumentar ou diminuir o volume. Certifique-se de que o número 
//do canal e o nível do volume permanecem dentro de faixas válidas.

import java.util.Scanner;

class Televisor {
    private int canal;
    private int volume;

    private static final int VOLUME_MIN = 0;
    private static final int VOLUME_MAX = 10;
    private static final int CANAL_MIN = 1;
    private static final int CANAL_MAX = 100;

    public Televisor() {
        this.canal = 1;
        this.volume = 5;
    }

    public void mudarCanal(int novoCanal) {
        if (novoCanal >= CANAL_MIN && novoCanal <= CANAL_MAX) {
            this.canal = novoCanal;
            System.out.println("Canal alterado para: " + canal);
        } else {
            System.out.println("Canal inválido. Informe um canal entre " + CANAL_MIN + " e " + CANAL_MAX + ".");
        }
    }

    public void aumentarVolume() {
        if (volume < VOLUME_MAX) {
            volume++;
            System.out.println("Volume aumentado para: " + volume);
        } else {
            System.out.println("Volume já está no máximo.");
        }
    }

    public void diminuirVolume() {
        if (volume > VOLUME_MIN) {
            volume--;
            System.out.println("Volume diminuído para: " + volume);
        } else {
            System.out.println("Volume já está no mínimo.");
        }
    }

    public void mostrarStatus() {
        System.out.println("Canal atual: " + canal + " | Volume atual: " + volume);
    }


 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Televisor tv = new Televisor();
        int opcao;

        do {
            System.out.println("\n--- MENU DO TELEVISOR ---");
            System.out.println("1 - Mudar canal");
            System.out.println("2 - Aumentar volume");
            System.out.println("3 - Diminuir volume");
            System.out.println("4 - Mostrar status");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o novo canal (1 a 100): ");
                    int novoCanal = scanner.nextInt();
                    tv.mudarCanal(novoCanal);
                    break;
                case 2:
                    tv.aumentarVolume();
                    break;
                case 3:
                    tv.diminuirVolume();
                    break;
                case 4:
                    tv.mostrarStatus();
                    break;
                case 0:
                    System.out.println("Desligando a TV...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
