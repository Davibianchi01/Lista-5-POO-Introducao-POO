import java.util.Scanner;

public class NomeSobrenome {
    private String nome;
    private String sobrenome;

    public void setNome(String nome) { this.nome = nome; }
    public String getNome() { return nome; }

    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }
    public String getSobrenome() { return sobrenome; }

    public String getNomeCompleto() { return nome + " " + sobrenome; }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NomeSobrenome p = new NomeSobrenome();
        System.out.print("Digite seu nome: ");
        p.setNome(sc.nextLine());
        System.out.print("Digite seu sobrenome: ");
        p.setSobrenome(sc.nextLine());
        System.out.println("Seu nome completo é: " + p.getNomeCompleto());
        sc.close();
    }
}
