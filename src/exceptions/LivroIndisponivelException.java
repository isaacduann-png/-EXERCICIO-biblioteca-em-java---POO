package exceptions;

public class LivroIndisponivelException extends RuntimeException {

    public LivroIndisponivelException(String titulo) {
        super("O livro '" + titulo + "' não está disponível.");
    }
}