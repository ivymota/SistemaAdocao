package excecoes;

public class CredenciaisInvalidasException extends Exception {
    public CredenciaisInvalidasException(String mensagem){
        super(mensagem);
    }
}
