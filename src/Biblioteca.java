import java.util.ArrayList;

public class Biblioteca {
    private String nome;
    private ArrayList<Livro> listadelivros = new ArrayList<>();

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
}
