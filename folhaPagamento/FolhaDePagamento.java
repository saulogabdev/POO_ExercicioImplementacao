package folhaPagamento;

import java.util.List;

public class FolhaDePagamento {
    public static void processarPagamentos(List<Funcionario> funcionarios) {
        System.out.println("--- RELATÓRIO DE PAGAMENTOS ---");
        for (Funcionario f : funcionarios) {
            System.out.printf("Nome: %s | Salário Final: R$ %.2f%n", f.getNome(), f.calcularSalario());
        }
    }
}
