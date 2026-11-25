package entidades;

import repositorio.*;
import servico.*;
import menu.*;
import java.time.LocalDate;

public class Main {
     public static void main(String[] args) throws Exception {
        // repositórios
        UsuarioRepositorio usuarioRepo = new UsuarioRepositorio();
        AnimalRepositorio animalRepo = new AnimalRepositorio();
        SolicitacaoRepositorio solicitacaoRepo = new SolicitacaoRepositorio();
        AtividadeRepositorio atividadeRepo = new AtividadeRepositorio();

        // serviços
        UsuarioServico usuarioServico = new UsuarioServico(usuarioRepo);
        AdocaoServico adocaoServico = new AdocaoServico(animalRepo, solicitacaoRepo);
        NotificacaoServico notificacaoServico = new NotificacaoServico(animalRepo, atividadeRepo);
        RelatorioServico relatorioServico = new RelatorioServico(animalRepo, solicitacaoRepo, usuarioRepo);

        // dados de teste (remova depois que o menu do administrador existir)
        animalRepo.adicionar(new Animal("Thor", Especie.CAO, "Labrador", 4, Porte.GRANDE, LocalDate.of(2026, 4, 15)));
        animalRepo.adicionar(new Animal("Mel", Especie.GATO, "Siamês", 2, Porte.PEQUENO, LocalDate.of(2026, 5, 2)));
        atividadeRepo.adicionar(new FeiraAdocao("Feira Central", "Feira de adoção", "Praça", LocalDate.now().plusDays(3), 5));
        atividadeRepo.adicionar(new Mutirao("Limpeza do Abrigo", "Limpeza geral", "Abrigo", LocalDate.now().plusDays(5), 1));
        usuarioRepo.adicionar(new Administrador("Admin", "admin", "admin123"));

        new MenuPrincipal(usuarioServico, animalRepo, solicitacaoRepo, atividadeRepo,
                          adocaoServico, notificacaoServico, relatorioServico).iniciar();
    }
}
