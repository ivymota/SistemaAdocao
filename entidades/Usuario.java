package entidades;

import excecoes.CredenciaisInvalidasException;

public abstract class Usuario {

    private String nome;
    private final String username;
    private String senha;
 
    public Usuario(String nome, String username, String senha) {
        this.nome = nome;
        this.username = username;
        this.senha = senha;
    }

    public String getNome() { return nome; }
    public String getUsername() { return username; }
    //Não fiz get senha pois quebra o encapsulamento
   
    //cada subclasse tem que implementar seu próprio menu
    public abstract void exibirMenu();

    //Essa função facilita o acesso ao tipo do Objeto no gerenciamento dos usuários e também a estenção do sistema
    public abstract String getTipo();
    

    public Usuario autenticar(String username, String senha) throws CredenciaisInvalidasException {
        if (!this.username.equals(username) || !this.senha.equals(senha)) {
            throw new CredenciaisInvalidasException("Credenciais Inválidas");
        }

        return this; //O método já retona o próprio objeto para facilitar o cadastro do usuário
    }
}