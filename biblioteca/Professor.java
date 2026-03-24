package biblioteca;

public class Professor extends Pessoa {
    private String departamento;

    public Professor() {
    }

    public Professor(String nome, String dataNasc, String depto) {
        super(nome, dataNasc);
        this.departamento = depto;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }
}
