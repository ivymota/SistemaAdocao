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
        System.out.println("1 - Visualisar Animais Disponíveis");
        System.out.println("2 - Solicitar Adoção");
        System.out.println("3 - Consultar Minhas Solicitações");
        System.out.println("4 - Participar de Eventos");
        System.out.println("5 - Histórico de Participações");
        System.out.println("6 - Notificações");
        System.out.println("0 - Sair");
    }

}
