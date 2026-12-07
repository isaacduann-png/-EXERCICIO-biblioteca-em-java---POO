package exceptions;

public class LivroNaoEncontradoException extends RuntimeException {

    public LivroNaoEncontradoException(String titulo) {
        super("O livro '" + titulo + "' não foi encontrado.");
    }
}