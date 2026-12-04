package service;
import java.util.ArrayList;

import model.Livro;
import model.Membro;

public class Biblioteca {
    private String nome;
    private ArrayList<Livro> listadelivros = new ArrayList<>();
    private ArrayList<Membro> listadeMembros = new ArrayList<>();

    public Biblioteca(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void adicionarLivro(Livro livro){
        listadelivros.add(livro);
    }
    public void listarLivros(){
        System.out.println("--- acervo de " + nome + " ---");
        for (Livro livro : listadelivros){
            System.out.println(livro);
        }
    }
    public void emprestarLivro(Membro membro, Livro livro){
        if (membro.getLivrosEmprestados().size() >= 3){
            System.out.println("não pode pegar mais livros. devolva os que ja tem");
        }else if(!livro.isDisponivel()){
            System.out.println("livro indisponível");
        } else{
            membro.adicionarLivro(livro);
            livro.setDisponivel(false);
            System.out.println("livro emprestado com sucesso");
        }
    }
}
