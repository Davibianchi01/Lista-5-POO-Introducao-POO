import java.util.Scanner;

public class Salario {
    private double valorHora;
    private double horasTrabalhadas;

    public void setValorHora(double valorHora) { this.valorHora = valorHora; }
    public double getValorHora() { return valorHora; }

    public void setHorasTrabalhadas(double horasTrabalhadas) { this.horasTrabalhadas = horasTrabalhadas; }
    public double getHorasTrabalhadas() { return horasTrabalhadas; }

    public double calcularSalarioBruto() {
        return valorHora * horasTrabalhadas;
    }

    public double calcularIR() {
        return calcularSalarioBruto() * 0.11;
    }

    public double calcularINSS() {
        return calcularSalarioBruto() * 0.08;
    }

    public double calcularSindicato() {
        return calcularSalarioBruto() * 0.05;
    }

    public double calcularDescontos() {
        return calcularIR() + calcularINSS() + calcularSindicato();
    }

    public double calcularSalarioLiquido() {
        return calcularSalarioBruto() - calcularDescontos();
    }

    public void mostrarResumo() {
        double bruto = calcularSalarioBruto();
        double ir = calcularIR();
        double inss = calcularINSS();
        double sindicato = calcularSindicato();
        double liquido = calcularSalarioLiquido();

        System.out.println("\n+ Salário Bruto : R$ " + bruto);
        System.out.println("- IR (11%) : R$ " + ir);
        System.out.println("- INSS (8%) : R$ " + inss);
        System.out.println("- Sindicato (5%) : R$ " + sindicato);
        System.out.println("= Salário Líquido : R$ " + liquido);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Salario s = new Salario();

        System.out.print("Digite quanto você ganha por hora: ");
        s.setValorHora(sc.nextDouble());

        System.out.print("Digite o número de horas trabalhadas no mês: ");
        s.setHorasTrabalhadas(sc.nextDouble());

        s.mostrarResumo();
    }
}
