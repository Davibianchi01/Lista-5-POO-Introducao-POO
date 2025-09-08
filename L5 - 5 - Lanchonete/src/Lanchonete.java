import java.util.Scanner;

public class Lanchonete {
    public static double calcularPreco(int codigo, int quantidade) {
        double preco = 0;
        switch (codigo) {
            case 100: preco = 1.20; break;
            case 101: preco = 1.30; break;
            case 102: preco = 1.50; break;
            case 103: preco = 1.20; break;
            case 104: preco = 1.30; break;
            case 105: preco = 1.00; break;
            default: preco = 0; break;
        }
        return preco * quantidade;
    }

    public static String nomeItem(int codigo) {
        switch (codigo) {
            case 100: return "Cachorro Quente";
            case 101: return "Bauru Simples";
            case 102: return "Bauru com ovo";
            case 103: return "Hambúrguer";
            case 104: return "Cheeseburguer";
            case 105: return "Refrigerante";
            default: return "Código inválido";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int codigo, quantidade;
        double totalGeral = 0;

        while (true) {
            System.out.print("Digite o código do item (ou 0 para encerrar): ");
            codigo = sc.nextInt();
            if (codigo == 0) break;

            System.out.print("Digite a quantidade: ");
            quantidade = sc.nextInt();

            double totalItem = calcularPreco(codigo, quantidade);
            totalGeral += totalItem;

            System.out.println(nomeItem(codigo) + " - Quantidade: " + quantidade + " - Total: R$ " + totalItem + "\n");
        }
        System.out.println("Total geral do pedido: R$ " + totalGeral);
    }
}
