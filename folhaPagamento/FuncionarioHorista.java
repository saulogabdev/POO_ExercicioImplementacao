package folhaPagamento;

public class FuncionarioHorista extends Funcionario {
    private int horasTrabalhadas;
    private double valorPorHora;

    public FuncionarioHorista(String nome, double salarioBase, int horas, double valor) {
        super(nome, salarioBase);
        this.horasTrabalhadas = horas;
        this.valorPorHora = valor;
    }

    @Override
    public double calcularSalario() {
        return horasTrabalhadas * valorPorHora;
    }
}