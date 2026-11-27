package menu;

import entidades.*;
import excecoes.*;
import repositorio.AnimalRepositorio;
import repositorio.AtividadeRepositorio;
import repositorio.SolicitacaoRepositorio;
import servico.AdocaoServico;
import servico.NotificacaoServico;
import servico.RelatorioServico;
import servico.UsuarioServico;

public class MenuPrincipal {

    private final UsuarioServico usuarioServico;
    private final AnimalRepositorio animalRepositorio;
    private final SolicitacaoRepositorio solicitacaoRepositorio;
    private final AtividadeRepositorio atividadeRepositorio;
    private final AdocaoServico adocaoServico;
    private final NotificacaoServico notificacaoServico;
    private final RelatorioServico relatorioServico;

public MenuPrincipal(UsuarioServico usuarioServico,
                     AnimalRepositorio animalRepositorio,
                     SolicitacaoRepositorio solicitacaoRepositorio,
                     AtividadeRepositorio atividadeRepositorio,
                     AdocaoServico adocaoServico,
                     NotificacaoServico notificacaoServico,
                    RelatorioServico relatorioServico) {
    this.usuarioServico = usuarioServico;
    this.animalRepositorio = animalRepositorio;
    this.solicitacaoRepositorio = solicitacaoRepositorio;
    this.atividadeRepositorio = atividadeRepositorio;
    this.adocaoServico = adocaoServico;
    this.notificacaoServico = notificacaoServico;
    this.relatorioServico = relatorioServico;  
}
    public void iniciar() {
        int opcao;
        do {
            System.out.println("=== SISTEMA DE GERENCIAMENTO DE ABRIGOS ===");
            System.out.println("1 - Fazer Login");
            System.out.println("2 - Realizar Cadastro");
            System.out.println("3 - Visualizar Animais Disponíveis");
            System.out.println("0 - Encerrar Programa");
            opcao = Entrada.lerInteiro("> ");

            switch (opcao) {
                case 1 -> fazerLogin();
                case 2 -> cadastrar();
                case 3 -> listarDisponiveis();
                case 0 -> System.out.println("Obrigado por utilizar o sistema!");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void fazerLogin() {
        String username = Entrada.lerTexto("Username: ");
        String senha = Entrada.lerTexto("Senha: ");
        try {
            Usuario logado = this.usuarioServico.login(username, senha);
            System.out.println("Bem-vindo(a), " + logado.getNome() + "!");

            if (logado instanceof Voluntario v) {
                new MenuVoluntario(v, this.animalRepositorio, this.solicitacaoRepositorio,
                                this.atividadeRepositorio, this.adocaoServico,
                                this.notificacaoServico).iniciar();
            } else if (logado instanceof Administrador adm) {
                new MenuAdministrador(adm, this.animalRepositorio,
                            this.solicitacaoRepositorio, this.relatorioServico).iniciar();
            } else if (logado instanceof Veterinario vet) {
                new MenuVeterinario(vet, this.animalRepositorio).iniciar();
            }else {
                System.out.println("Menu deste perfil ainda não implementado.");
            }
        } catch (CredenciaisInvalidasException e) {
            System.out.println(e.getMessage());
        }
}
    private void cadastrar() {
        System.out.println("Cadastrar como: 1 - Voluntário | 2 - Veterinário");
        int tipo = Entrada.lerInteiro("> ");
        if (tipo != 1 && tipo != 2) {
            System.out.println("Opção inválida.");
            return;
        }

        String nome = Entrada.lerTexto("Nome: ");
        String username = Entrada.lerTexto("Username: ");
        String senha = Entrada.lerTexto("Senha: ");

        Usuario novo;
        if (tipo == 1) {
            novo = new Voluntario(nome, username, senha);
        } else {
            novo = new Veterinario(nome, username, senha);
        }

        try {
            this.usuarioServico.cadastrar(novo);
            System.out.println("Cadastro realizado com sucesso!");
        } catch (UsernameJaExisteException e) {
            System.out.println(e.getMessage());
        }
    }

    private void listarDisponiveis() {
        for (Animal a : this.animalRepositorio.listarDisponiveis()) {
            System.out.println(a);
        }
    }
}