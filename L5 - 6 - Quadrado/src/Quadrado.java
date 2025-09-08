import java.util.Scanner;

public class Quadrado {
    private double lado;

    public void setLado(double lado) { this.lado = lado; }
    public double getLado() { return lado; }

    public double calcularArea() {
        return lado * lado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Quadrado q = new Quadrado();

        System.out.print("Digite o tamanho do lado do quadrado: ");
        q.setLado(sc.nextDouble());

        System.out.println("Lado do quadrado: " + q.getLado());
        System.out.println("Área do quadrado: " + q.calcularArea());

        System.out.print("Deseja alterar o tamanho do lado? (1-Sim / 0-Não): ");
        int opcao = sc.nextInt();
        if (opcao == 1) {
            System.out.print("Digite o novo tamanho do lado: ");
            q.setLado(sc.nextDouble());
            System.out.println("Novo lado do quadrado: " + q.getLado());
            System.out.println("Nova área do quadrado: " + q.calcularArea());
        }
    }
}
