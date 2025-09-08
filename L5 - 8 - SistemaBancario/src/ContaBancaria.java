import java.util.Scanner;
public class ContaBancaria {
    private int numeroConta;
    private String nome;
    private double saldo;
    public ContaBancaria(int numeroConta, String nome, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.nome = nome;
        this.saldo = saldoInicial;
    }

    public void setNome(String nome) { this.nome = nome; }
    public String getNome() { return nome; }

    public int getNumeroConta() { return numeroConta; }
    public double getSaldo() { return saldo; }

    public boolean depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            return true;
        }
        return false;
    }

    public boolean sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void mostrarConta() {
        System.out.println("\nNúmero da conta: " + numeroConta);
        System.out.println("Nome do titular: " + nome);
        System.out.println("Saldo: R$ " + saldo);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número da conta: ");
        int numero = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite o nome do titular: ");
        String nome = sc.nextLine();

        System.out.print("Digite o saldo inicial: ");
        double saldoInicial = sc.nextDouble();

        ContaBancaria conta = new ContaBancaria(numero, nome, saldoInicial);
        conta.mostrarConta();

        System.out.print("\nDeseja alterar o nome? (S/N): ");
        sc.nextLine();
        String resp = sc.nextLine();
        if (resp.equalsIgnoreCase("S")) {
            System.out.print("Digite o novo nome: ");
            conta.setNome(sc.nextLine());
        }

        System.out.print("Deseja fazer um depósito? (Digite valor ou 0 para não): ");
        double valor = sc.nextDouble();
        if (valor > 0) {
            if (conta.depositar(valor)) System.out.println("Depósito realizado com sucesso!");
            else System.out.println("Depósito inválido!");
        }

        System.out.print("Deseja fazer um saque? (Digite valor ou 0 para não): ");
        valor = sc.nextDouble();
        if (valor > 0) {
            if (conta.sacar(valor)) System.out.println("Saque realizado com sucesso!");
            else System.out.println("Saldo insuficiente ou valor inválido!");
        }

        System.out.println("\nDados finais da conta:");
        conta.mostrarConta();
    }
}
