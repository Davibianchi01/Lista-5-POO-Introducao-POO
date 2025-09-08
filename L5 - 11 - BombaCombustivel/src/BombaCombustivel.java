import java.util.Scanner;

public class BombaCombustivel {
    private String tipoCombustivel;
    private double valorLitro;
    private double quantidadeCombustivel;

    public BombaCombustivel(String tipoCombustivel, double valorLitro, double quantidadeCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
        this.valorLitro = valorLitro;
        this.quantidadeCombustivel = quantidadeCombustivel;
    }

    public void abastecerPorValor(double valor) {
        double litros = valor / valorLitro;
        if (litros <= quantidadeCombustivel) {
            quantidadeCombustivel -= litros;
            System.out.println("Abastecido " + litros + " litros.");
        } else {
            System.out.println("Não há combustível suficiente na bomba.");
        }
    }

    public void abastecerPorLitro(double litros) {
        double valor = litros * valorLitro;
        if (litros <= quantidadeCombustivel) {
            quantidadeCombustivel -= litros;
            System.out.println("Valor a ser pago: R$ " + valor);
        } else {
            System.out.println("Não há combustível suficiente na bomba.");
        }
    }

    public void alterarValor(double novoValor) {
        valorLitro = novoValor;
    }

    public void alterarCombustivel(String novoTipo) {
        tipoCombustivel = novoTipo;
    }

    public void alterarQuantidadeCombustivel(double novaQuantidade) {
        quantidadeCombustivel = novaQuantidade;
    }

    public void mostrarStatus() {
        System.out.println("\nTipo de combustível: " + tipoCombustivel);
        System.out.println("Valor por litro: R$ " + valorLitro);
        System.out.println("Quantidade na bomba: " + quantidadeCombustivel + " litros");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BombaCombustivel bomba = new BombaCombustivel("Gasolina", 5.50, 1000);

        int opcao;
        do {
            bomba.mostrarStatus();
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Abastecer por valor");
            System.out.println("2 - Abastecer por litro");
            System.out.println("3 - Alterar valor do litro");
            System.out.println("4 - Alterar tipo de combustível");
            System.out.println("5 - Alterar quantidade de combustível na bomba");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();

            switch(opcao) {
                case 1:
                    System.out.print("Informe o valor a abastecer: ");
                    double valor = sc.nextDouble();
                    bomba.abastecerPorValor(valor);
                    break;
                case 2:
                    System.out.print("Informe a quantidade de litros: ");
                    double litros = sc.nextDouble();
                    bomba.abastecerPorLitro(litros);
                    break;
                case 3:
                    System.out.print("Informe o novo valor do litro: ");
                    double novoValor = sc.nextDouble();
                    bomba.alterarValor(novoValor);
                    break;
                case 4:
                    sc.nextLine();
                    System.out.print("Informe o novo tipo de combustível: ");
                    String novoTipo = sc.nextLine();
                    bomba.alterarCombustivel(novoTipo);
                    break;
                case 5:
                    System.out.print("Informe a nova quantidade de combustível: ");
                    double novaQuant = sc.nextDouble();
                    bomba.alterarQuantidadeCombustivel(novaQuant);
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
