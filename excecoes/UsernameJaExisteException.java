package excecoes;

public class UsernameJaExisteException extends Exception {
    public UsernameJaExisteException(String username) {
        super("O username '" + username + "' já está em uso.");
    }
}