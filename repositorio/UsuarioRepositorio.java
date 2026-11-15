package repositorio;

import excecoes.*;
import entidades.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepositorio {

    private final List<Usuario> usuarios = new ArrayList<>();

    public void adicionar(Usuario usuario) throws UsernameJaExisteException {
        
        for(Usuario u : usuarios) {
            if(u.getUsername().equals(usuario.getUsername())) {
                throw new UsernameJaExisteException(usuario.getUsername());
            }
        }

        usuarios.add(usuario);
    }

    public Usuario buscarPorUsername(String username) throws EntidadeNaoEncontradaException {

        for(Usuario u : usuarios) {
            if(u.getUsername().equals(username)) {
                return u;
            } 
        }

        throw new EntidadeNaoEncontradaException("Usuário não encontrado!");
    } 

    public Usuario autenticar(String username , String senha) throws CredenciaisInvalidasException {

        for(Usuario u : usuarios) {
            if(u.getUsername().equals(username)) {
                return u.autenticar(username, senha); // já lança a exceção se não corresponder
            }
        }

        throw new CredenciaisInvalidasException("Credenciais Inválidas!");
    }
    
    public void remover (Usuario usuario) {
        usuarios.remove(usuario);
    }

    public List<Usuario> listarTodos() {
        return new ArrayList<>(this.usuarios);
    }

}
