package exceptions;

public class OpcaoInvalidaException extends RuntimeException {
    public OpcaoInvalidaException(){
        System.out.println("Erro: Opção invalida.");
    }
    public OpcaoInvalidaException(String message) {
        super(message);
    }
}
