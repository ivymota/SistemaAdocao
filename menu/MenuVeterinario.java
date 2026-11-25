package menu;

import entidades.*;
import excecoes.*;
import java.time.LocalDate;
import repositorio.*;

public class MenuVeterinario {

    private final Veterinario veterinario;
    private final AnimalRepositorio animalRepositorio;

    public MenuVeterinario(Veterinario veterinario, AnimalRepositorio animalRepositorio) {
        this.veterinario = veterinario;
        this.animalRepositorio = animalRepositorio;
    }

    public void iniciar() {
        int opcao;
        do {
            this.veterinario.exibirMenu();
            opcao = Entrada.lerInteiro("> ");

            switch (opcao) {
                case 4 -> registrarVacina();
                case 1, 2, 3, 5, 6 -> System.out.println("Funcionalidade em desenvolvimento.");
                case 0 -> System.out.println("Saindo da área do veterinário...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void registrarVacina() {
        int id = Entrada.lerInteiro("Id do animal: ");
        try {
            Animal animal = this.animalRepositorio.buscarPorId(id);

            String nome = Entrada.lerTexto("Nome da vacina: ");
            LocalDate data = Entrada.lerData("Data da aplicação");
            LocalDate proximaDose = Entrada.lerData("Data da próxima dose");

            Vacina vacina = new Vacina(nome, data, proximaDose, this.veterinario);
            animal.getRegistroMedico().registrarVacina(this.veterinario, vacina);
            System.out.println("Vacina registrada para " + animal.getNome() + ".");
        } catch (EntidadeNaoEncontradaException | VacinaDuplicadaException e) {
            System.out.println(e.getMessage());
        }
    }
}