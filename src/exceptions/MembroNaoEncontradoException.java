package exceptions;

public class MembroNaoEncontradoException extends RuntimeException {

    public MembroNaoEncontradoException(String nome) {
        super("O membro '" + nome + "' não foi encontrado.");
    }
}