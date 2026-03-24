package folhaPagamento;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        List<Funcionario> listaFuncionarios = new ArrayList<>();
        
        Funcionario h1 = new FuncionarioHorista("João Silva", 0, 160, 50.0);
        
        Funcionario c1 = new FuncionarioComissionado("Maria Souza", 2000.0, 50000.0, 5.0);
        
        Funcionario b1 = new FuncionarioBonificado("Ricardo Rojo", 3000.0 , 1000.0);

        listaFuncionarios.add(h1);
        listaFuncionarios.add(c1);
        listaFuncionarios.add(b1);
    
        FolhaDePagamento.processarPagamentos(listaFuncionarios);
    }
}
