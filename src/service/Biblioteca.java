package service;
import java.util.ArrayList;

import exceptions.*;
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
     public void adicionarMembro(Membro membro){
        listadeMembros.add(membro);
    }

    public void listarLivros(){
        System.out.println("--- acervo de " + nome + " ---");
        for (Livro livro : listadelivros){
            System.out.println(livro);
        }
    }
    public void listarMembros(){
        System.out.println("--- acervo de " + nome + " ---");
        for (Membro membro : listadeMembros){
            System.out.println(membro);
        }
    }

    public Membro procurarMembro(String nome){
        for(Membro membro : listadeMembros){
            if(membro.getNome().equalsIgnoreCase(nome)){
                return membro;
            }
        }
        throw new MembroNaoEncontradoException(nome);
    }
    public Livro procurarLivro(String titulo){
        for(Livro livro : listadelivros){
            if(livro.getTitulo().equalsIgnoreCase(titulo)){
                return livro;
            }
        }
        throw new LivroNaoEncontradoException(nome);
    }
    public void emprestarLivro(String membroString, String livroString){
        Livro livro = procurarLivro(livroString);
        Membro membro = procurarMembro(membroString);
        if (membro.getLivrosEmprestados().size() >= 3){
            System.out.println("não pode pegar mais livros. devolva os que ja tem");
        }else if(!livro.isDisponivel()){
            throw new LivroIndisponivelException(livro.getTitulo());
        } else{
            membro.adicionarLivro(livro);
            livro.setDisponivel(false);
            System.out.println("livro emprestado com sucesso");
        }
    }
    public void receberLivro(String livroString, String membroString){
        Livro livro = procurarLivro(livroString);
        Membro membro = procurarMembro(membroString);
        if(membro.possuiLivro(livro)){
            membro.removerLivro(livro);
            livro.setDisponivel(true);
            System.out.println("livro devolvido");
        }else{
            System.out.println("esse membro não possui esse livro.");
        }

    }
}
