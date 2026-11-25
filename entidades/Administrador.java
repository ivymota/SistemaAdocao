package entidades;

public class Administrador extends Usuario {
    public Administrador(String nome, String username, String senha) {
        super(nome, username, senha);
    }

    @Override
    public String getTipo() { return "Administrador"; }

    @Override
    public void exibirMenu() {
    System.out.println("=== ÁREA DO ADMINISTRADOR ===");
    System.out.println("1 - Gerenciar Animais");
    System.out.println("2 - Gerenciar Usuários");
    System.out.println("3 - Aprovar Adoções");
    System.out.println("4 - Gerenciar Eventos");
    System.out.println("5 - Relatórios");
    System.out.println("6 - Estatísticas");
    System.out.println("7 - Notificações");
    System.out.println("0 - Sair");
}

}
