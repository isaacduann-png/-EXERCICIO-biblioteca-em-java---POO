public class Livro {
    private String titulo;
    private String autor;
    private String anoPublicacao;
    private boolean disponivel;

    public Livro(String titulo, String autor, String anoPublicacao, boolean disponivel){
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

    public String getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(String anoPublicacao) {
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
        return "livro{" +
                "titulo='" + titulo + '-' +
                ", autor='" + autor + '-' +
                ", anoPublicacao='" + anoPublicacao + '-' +
                ", disponivel=" + disponivel +
                '}';
    }
}
