package model;
import java.util.ArrayList;

public class Membro {
    private String nome;
    private String matricula;
    private ArrayList<Livro> livrosEmprestados = new ArrayList<>();

    public Membro(String nome, String matricula){
        this.nome = nome;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public ArrayList<Livro> getLivrosEmprestados() {
        return livrosEmprestados;
    }

    public void adicionarLivro(Livro livro){
        livrosEmprestados.add(livro);
    }
    public void removerLivro(Livro livro){
        livrosEmprestados.remove(livro);
    }
    public boolean possuiLivro(Livro livro){
        return livrosEmprestados.contains(livro);
    }


    @Override
    public String toString() {
        ArrayList<String> titulos = new ArrayList<>();
        for (Livro livro : livrosEmprestados){
        titulos.add(livro.getTitulo());}

        return "membro -> " +
                "nome:" + nome + " - " +
                "matricula: " + matricula + " - " + 
                "livros:" + titulos;
    }
}
