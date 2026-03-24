package folhaPagamento;

public class FuncionarioComissionado extends Funcionario {
    protected double vendasMensais;
    protected double percentualComissao;

    public FuncionarioComissionado(String nome, double salarioBase, double vendas, double percentual) {
        super(nome, salarioBase);
        this.vendasMensais = vendas;
        this.percentualComissao = percentual;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (vendasMensais * (percentualComissao / 100));
    }
}