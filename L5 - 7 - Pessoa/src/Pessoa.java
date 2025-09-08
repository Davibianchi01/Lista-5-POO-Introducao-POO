import java.util.Scanner;
public class Pessoa {
    private String nome;
    private int idade;
    private double peso;
    private double altura;
    public void setNome(String nome) { this.nome = nome; }
    public String getNome() { return nome; }

    public void setIdade(int idade) { this.idade = idade; }
    public int getIdade() { return idade; }

    public void setPeso(double peso) { this.peso = peso; }
    public double getPeso() { return peso; }

    public void setAltura(double altura) { this.altura = altura; }
    public double getAltura() { return altura; }

    public void envelhecer() {
        idade++;
        if (idade <= 21) {
            altura += 0.5;
        }
    }

    public void engordar(double kg) {
        peso += kg;
    }

    public void emagrecer(double kg) {
        peso -= kg;
    }

    public void crescer(double cm) {
        altura += cm;
    }

    public void mostrarPessoa() {
        System.out.println("\nNome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Altura: " + altura + " cm");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pessoa p = new Pessoa();

        System.out.print("Digite o nome: ");
        p.setNome(sc.nextLine());

        System.out.print("Digite a idade: ");
        p.setIdade(sc.nextInt());

        System.out.print("Digite o peso (kg): ");
        p.setPeso(sc.nextDouble());

        System.out.print("Digite a altura (cm): ");
        p.setAltura(sc.nextDouble());

        p.mostrarPessoa();

        System.out.print("\nDeseja envelhecer 1 ano? (1-Sim / 0-Não): ");
        int op = sc.nextInt();
        if (op == 1) {
            p.envelhecer();
            System.out.println("Após envelhecer:");
            p.mostrarPessoa();
        }

        System.out.print("\nDeseja engordar? (Digite kg, ou 0 para não): ");
        double kg = sc.nextDouble();
        if (kg > 0) p.engordar(kg);

        System.out.print("Deseja emagrecer? (Digite kg, ou 0 para não): ");
        kg = sc.nextDouble();
        if (kg > 0) p.emagrecer(kg);

        System.out.print("Deseja crescer? (Digite cm, ou 0 para não): ");
        double cm = sc.nextDouble();
        if (cm > 0) p.crescer(cm);

        System.out.println("\nDados finais da pessoa:");
        p.mostrarPessoa();
    }
}
