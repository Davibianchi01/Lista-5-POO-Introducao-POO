import java.util.Scanner;

public class Operacoes {
    private int n1;
    private int n2;

    public void setN1(int n1) { this.n1 = n1; }
    public int getN1() { return n1; }

    public void setN2(int n2) { this.n2 = n2; }
    public int getN2() { return n2; }

    public void calcularOperacoes() {
        System.out.println("\nResultados das operações básicas:");

        int soma = n1 + n2;
        System.out.println(n1 + " + " + n2 + " = " + soma);

        int subtracao = n1 - n2;
        System.out.println(n1 + " - " + n2 + " = " + subtracao);

        int multiplicacao = n1 * n2;
        System.out.println(n1 + " * " + n2 + " = " + multiplicacao);

        if (n2 != 0) {
            double divisao = (double) n1 / n2;
            System.out.println(n1 + " / " + n2 + " = " + divisao);
        } else {
            System.out.println("Divisão por zero não é permitida.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Operacoes calc = new Operacoes();

        System.out.print("Digite o primeiro número: ");
        calc.setN1(sc.nextInt());

        System.out.print("Digite o segundo número: ");
        calc.setN2(sc.nextInt());

        calc.calcularOperacoes();
    }
}
