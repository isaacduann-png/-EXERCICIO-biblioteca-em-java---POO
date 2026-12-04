package model;
public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;

    public Livro(String titulo, String autor, int anoPublicacao, boolean disponivel){
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = disponivel;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public boolean emprestar(){
        if(isDisponivel()){
            setDisponivel(false);
            return true;
        }else{
            return false;
        }
    }
    public void devolver(){
        setDisponivel(true);
    }

    @Override
    public String toString() {
        return "livro -> " +
                "titulo: " + titulo + " - " +
                "autor: " + autor + " - " +
                anoPublicacao + " - " +
                (disponivel ? "Disponivel" : "Emprestado");
    }
}
