package model;
import java.util.ArrayList;

import service.Biblioteca;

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

    public void pegarEmprestado(Biblioteca biblioteca, Livro livro){
        biblioteca.emprestarLivro(this, livro);
    }
}
