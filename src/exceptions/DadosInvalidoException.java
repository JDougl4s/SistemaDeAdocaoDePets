package exceptions;

public class DadosInvalidoException extends RuntimeException {
    public DadosInvalidoException() {
        super("Erro: Dados invalidos.");
    }

    public DadosInvalidoException(String message) {
        super(message);
    }
}
