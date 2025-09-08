import java.util.Scanner;

public class Intervalo {
    private int n1;
    private int n2;

    public void setN1(int n1) { this.n1 = n1; }
    public int getN1() { return n1; }

    public void setN2(int n2) { this.n2 = n2; }
    public int getN2() { return n2; }

    public void mostrarIntervalo() {
        int inicio = n1;
        int fim = n2;

        if (n1 > n2) {
            System.out.println("Os valores foram informados em ordem inversa. Invertendo...");
            inicio = n2;
            fim = n1;
        }

        System.out.println("Números no intervalo:");
        for (int i = inicio; i <= fim; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Intervalo intervalo = new Intervalo();

        System.out.print("Digite o primeiro número: ");
        intervalo.setN1(sc.nextInt());

        System.out.print("Digite o segundo número: ");
        intervalo.setN2(sc.nextInt());

        intervalo.mostrarIntervalo();

        sc.close();
    }
}
