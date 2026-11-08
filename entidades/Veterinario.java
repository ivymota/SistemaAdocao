package entidades;

public class Veterinario extends Usuario {
    public Veterinario(String nome, String username, String senha) {
        super(nome, username, senha);
    }

    @Override
    public String getTipo() { return "Veterinário"; }

    @Override
    public void exibirMenu() {
        System.out.println("=== ÁREA DO VETERINÁRIO ===");
        System.out.println("1 - Consultar Animais");
        System.out.println("2 - Registrar Atendimento");
        System.out.println("3 - Atualizar Tratamento");
        System.out.println("4 - Registrar Vacinação");
        System.out.println("5 - Emitir Relatório Médico");
        System.out.println("6 - Notificações");
        System.out.println("0 - Sair");
    }


}
