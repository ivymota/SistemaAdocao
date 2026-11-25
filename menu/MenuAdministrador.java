package menu;

import entidades.Administrador;
import entidades.Animal;
import entidades.Especie;
import entidades.Porte;
import entidades.SolicitacaoAdocao;
import excecoes.EntidadeNaoEncontradaException;
import excecoes.RemocaoNaoPermitidaException;
import java.time.LocalDate;
import java.util.List;
import repositorio.AnimalRepositorio;
import repositorio.SolicitacaoRepositorio;
import servico.RelatorioServico;

public class MenuAdministrador {

    private final Administrador administrador;
    private final AnimalRepositorio animalRepositorio;
    private final SolicitacaoRepositorio solicitacaoRepositorio;
    private final RelatorioServico relatorioServico;

    public MenuAdministrador(Administrador administrador,
                             AnimalRepositorio animalRepositorio,
                             SolicitacaoRepositorio solicitacaoRepositorio,
                             RelatorioServico relatorioServico) {
        this.administrador = administrador;
        this.animalRepositorio = animalRepositorio;
        this.solicitacaoRepositorio = solicitacaoRepositorio;
        this.relatorioServico = relatorioServico;
    }

    public void iniciar() {
        int opcao;
        do {
            this.administrador.exibirMenu();
            opcao = Entrada.lerInteiro("> ");

            switch (opcao) {
                case 1 -> gerenciarAnimais();
                case 3 -> aprovarAdocoes();
                case 6 -> mostrarEstatisticas();
                case 2, 4, 5, 7 -> System.out.println("Funcionalidade em desenvolvimento.");
                case 0 -> System.out.println("Saindo da área do administrador...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // ---------- GERENCIAR ANIMAIS ----------

    private void gerenciarAnimais() {
        int opcao;
        do {
            System.out.println("--- GERENCIAR ANIMAIS ---");
            System.out.println("1 - Cadastrar animal");
            System.out.println("2 - Remover animal");
            System.out.println("3 - Listar todos");
            System.out.println("0 - Voltar");
            opcao = Entrada.lerInteiro("> ");

            switch (opcao) {
                case 1 -> cadastrarAnimal();
                case 2 -> removerAnimal();
                case 3 -> listarTodos();
                case 0 -> { }
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrarAnimal() {
        String nome = Entrada.lerTexto("Nome: ");

        System.out.println("Espécie: 1 - Cão | 2 - Gato | 3 - Outros");
        Especie especie;
        try {
            especie = Especie.fromCodigo(Entrada.lerInteiro("> "));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        String raca = Entrada.lerTexto("Raça: ");
        int idade = Entrada.lerInteiro("Idade (anos): ");
        if (idade < 0) {
            System.out.println("A idade não pode ser negativa.");
            return;
        }

        System.out.println("Porte: 1 - Pequeno | 2 - Médio | 3 - Grande");
        int escolhaPorte = Entrada.lerInteiro("> ");
        if (escolhaPorte < 1 || escolhaPorte > 3) {
            System.out.println("Porte inválido.");
            return;
        }
        Porte porte = Porte.values()[escolhaPorte - 1];

        LocalDate dataResgate = Entrada.lerData("Data do resgate");

        Animal novo = new Animal(nome, especie, raca, idade, porte, dataResgate);
        this.animalRepositorio.adicionar(novo);
        System.out.println("Animal cadastrado: " + novo);
    }

    private void removerAnimal() {
        int id = Entrada.lerInteiro("Id do animal: ");
        try {
            Animal animal = this.animalRepositorio.buscarPorId(id);
            this.animalRepositorio.remover(animal);   // regra 1 dentro do repositório
            System.out.println("Animal removido.");
        } catch (EntidadeNaoEncontradaException | RemocaoNaoPermitidaException e) {
            System.out.println(e.getMessage());
        }
    }

    private void listarTodos() {
        List<Animal> todos = this.animalRepositorio.listarTodos();
        if (todos.isEmpty()) {
            System.out.println("Nenhum animal cadastrado.");
            return;
        }
        for (Animal a : todos) {
            System.out.println(a);
        }
    }

    // ---------- APROVAR ADOÇÕES ----------

    private void aprovarAdocoes() {
        List<SolicitacaoAdocao> pendentes = this.solicitacaoRepositorio.listarPendentes();
        if (pendentes.isEmpty()) {
            System.out.println("Nenhuma solicitação pendente.");
            return;
        }
        for (int i = 0; i < pendentes.size(); i++) {
            SolicitacaoAdocao s = pendentes.get(i);
            System.out.println((i + 1) + " - " + s.getAnimal().getNome()
                    + " | solicitante: " + s.getSolicitante().getNome() + " | " + s.getData());
        }

        int escolha = Entrada.lerInteiro("Escolha a solicitação (0 para voltar): ");
        if (escolha < 1 || escolha > pendentes.size()) {
            return;
        }
        SolicitacaoAdocao escolhida = pendentes.get(escolha - 1);

        System.out.println("1 - Aprovar | 2 - Rejeitar");
        int decisao = Entrada.lerInteiro("> ");
        if (decisao == 1) {
            escolhida.aprovar(this.administrador);
            System.out.println("Adoção aprovada!");
        } else if (decisao == 2) {
            escolhida.rejeitar(this.administrador);
            System.out.println("Solicitação rejeitada.");
        } else {
            System.out.println("Opção inválida.");
        }
    }

    // ---------- ESTATÍSTICAS ----------

    private void mostrarEstatisticas() {
        System.out.println("=== ESTATÍSTICAS GERAIS ===");
        System.out.println("Animais cadastrados: " + this.relatorioServico.totalAnimaisResgatados());
        System.out.println("Adoções realizadas: " + this.relatorioServico.totalAdocoesRealizadas());
        System.out.println("Animais em tratamento: " + this.relatorioServico.animaisEmTratamento().size());
        System.out.println("Voluntários ativos: " + this.relatorioServico.totalVoluntariosAtivos());
        System.out.println("Taxa de adoção: "
                + String.format("%.1f", this.relatorioServico.taxaDeAdocao()) + "%");
    }
}