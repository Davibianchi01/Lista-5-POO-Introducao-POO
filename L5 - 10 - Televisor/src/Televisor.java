import java.util.Scanner;

public class Televisor {
    private int canal;
    private int volume;

    public Televisor(int canalInicial, int volumeInicial) {
        if (canalInicial >= 1 && canalInicial <= 100) this.canal = canalInicial;
        else this.canal = 1;
        if (volumeInicial >= 0 && volumeInicial <= 100) this.volume = volumeInicial;
        else this.volume = 50;
    }

    public int getCanal() { return canal; }
    public int getVolume() { return volume; }

    public void mudarCanal(int novoCanal) {
        if (novoCanal >= 1 && novoCanal <= 100) canal = novoCanal;
    }

    public void aumentarVolume() {
        if (volume < 100) volume++;
    }

    public void diminuirVolume() {
        if (volume > 0) volume--;
    }

    public void mostrarStatus() {
        System.out.println("\nCanal atual: " + canal);
        System.out.println("Volume atual: " + volume);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Televisor tv = new Televisor(1, 50);

        int opcao;
        do {
            tv.mostrarStatus();
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Mudar canal");
            System.out.println("2 - Aumentar volume");
            System.out.println("3 - Diminuir volume");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();

            switch(opcao) {
                case 1:
                    System.out.print("Digite o número do canal (1 a 100): ");
                    int canal = sc.nextInt();
                    tv.mudarCanal(canal);
                    break;
                case 2:
                    tv.aumentarVolume();
                    break;
                case 3:
                    tv.diminuirVolume();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while(opcao != 0);

        sc.close();
    }
}
