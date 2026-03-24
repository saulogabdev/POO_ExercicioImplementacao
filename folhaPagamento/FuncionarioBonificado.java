package folhaPagamento;

public class FuncionarioBonificado extends Funcionario {
    protected double bonus;

    public FuncionarioBonificado() {
    }

    public FuncionarioBonificado(String nome, double salarioBase, double bonus) {
        super(nome, salarioBase);
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}