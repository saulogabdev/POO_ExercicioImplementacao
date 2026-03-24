package biblioteca;

public class Pessoa {
    protected String nome;
    protected String dataNasc;

    public Pessoa() {
    }

    public Pessoa(String nome, String dataNasc) {
        this.nome = nome;
        this.dataNasc = dataNasc;
    }
    
    public String getNome() { 
        return nome; 
    }

    public void setNome(String nome) { 
        this.nome = nome;
    }

    public String getDataNasc() { 
        return dataNasc; 
    }
    
    public void setDataNasc(String dataNasc) { 
        this.dataNasc = dataNasc;
    }
}
