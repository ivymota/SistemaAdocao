package menu;

import entidades.*;
import excecoes.*;
import java.util.List;
import repositorio.*;
import servico.*;

public class MenuVoluntario {

    private final Voluntario voluntario;
    private final AnimalRepositorio animalRepositorio;
    private final SolicitacaoRepositorio solicitacaoRepositorio;
    private final AtividadeRepositorio atividadeRepositorio;
    private final AdocaoServico adocaoServico;
    private final NotificacaoServico notificacaoServico;

    public MenuVoluntario(Voluntario voluntario,
                          AnimalRepositorio animalRepositorio,
                          SolicitacaoRepositorio solicitacaoRepositorio,
                          AtividadeRepositorio atividadeRepositorio,
                          AdocaoServico adocaoServico,
                          NotificacaoServico notificacaoServico) {
        this.voluntario = voluntario;
        this.animalRepositorio = animalRepositorio;
        this.solicitacaoRepositorio = solicitacaoRepositorio;
        this.atividadeRepositorio = atividadeRepositorio;
        this.adocaoServico = adocaoServico;
        this.notificacaoServico = notificacaoServico;
    }

    public void iniciar() {
        int opcao;
        do {
            this.voluntario.exibirMenu();
            opcao = Entrada.lerInteiro("> ");

            switch (opcao) {
                case 1 -> listarDisponiveis();
                case 2 -> solicitarAdocao();
                case 3 -> consultarSolicitacoes();
                case 4 -> participarDeEvento();
                case 5 -> mostrarHistorico();
                case 6 -> mostrarNotificacoes();
                case 0 -> System.out.println("Saindo da área do voluntário...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

        private void listarDisponiveis() {
        List<Animal> disponiveis = this.animalRepositorio.listarDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("Nenhum animal disponível no momento.");
            return;
        }
        for (Animal a : disponiveis) {
            System.out.println(a);
        }
    }

    private void solicitarAdocao() {
        int id = Entrada.lerInteiro("Id do animal: ");
        try {
            this.adocaoServico.solicitar(this.voluntario, id);
            System.out.println("Solicitação enviada! Aguarde a análise do administrador.");
        } catch (AnimalIndisponivelException | EntidadeNaoEncontradaException e) {
            System.out.println(e.getMessage());
        }
    }

    private void consultarSolicitacoes() {
        List<SolicitacaoAdocao> minhas = this.solicitacaoRepositorio.listarPorVoluntario(this.voluntario);
        if (minhas.isEmpty()) {
            System.out.println("Você ainda não fez solicitações.");
            return;
        }
        for (SolicitacaoAdocao s : minhas) {
            System.out.println(s.getAnimal().getNome() + " | " + s.getData() + " | " + s.getStatusSolicitacao());
        }
    }

    private void participarDeEvento() {
        List<Atividade> futuras = this.atividadeRepositorio.listarFuturas();
        if (futuras.isEmpty()) {
            System.out.println("Nenhum evento disponível no momento.");
            return;
        }
        for (int i = 0; i < futuras.size(); i++) {
            System.out.println((i + 1) + " - " + futuras.get(i));
        }

        int escolha = Entrada.lerInteiro("Escolha o evento (0 para voltar): ");
        if (escolha < 1 || escolha > futuras.size()) {
            return;
        }

        Atividade escolhida = futuras.get(escolha - 1);
        try {
            escolhida.inscrever(this.voluntario);
            System.out.println("Inscrição realizada!");
        } catch (VagasEsgotadasException e) {
            System.out.println(e.getMessage());
        }
    }

    private void mostrarHistorico() {
        List<Atividade> historico = this.voluntario.getHistoricoParticipacoes();
        if (historico.isEmpty()) {
            System.out.println("Você ainda não participou de nenhuma atividade.");
            return;
        }
        for (Atividade a : historico) {
            System.out.println(a);
        }
    }

    private void mostrarNotificacoes() {
        List<String> mensagens = this.notificacaoServico.gerarNotificacoes();
        if (mensagens.isEmpty()) {
            System.out.println("Nenhuma notificação.");
            return;
        }
        for (String m : mensagens) {
            System.out.println("[!] " + m);
        }
    }

}