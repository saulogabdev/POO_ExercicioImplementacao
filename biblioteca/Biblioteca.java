package biblioteca;

public class Biblioteca {
    private String nomeBiblioteca;
    private String endereco;
    private Livro[] listaLivros;

    public Biblioteca() {}
    public Biblioteca(String nome, String endereco, Livro[] livros) {
        this.nomeBiblioteca = nome;
        this.endereco = endereco;
        this.listaLivros = livros;
    }

    public String getNomeBiblioteca() {
        return nomeBiblioteca;
    }
    public void setNomeBiblioteca(String nomeBiblioteca) {
        this.nomeBiblioteca = nomeBiblioteca;
    }
    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    public Livro[] getListaLivros() {
        return listaLivros;
    }
    public void setListaLivros(Livro[] listaLivros) {
        this.listaLivros = listaLivros;
    }
}

