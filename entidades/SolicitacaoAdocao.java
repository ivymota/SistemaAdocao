package entidades;

import java.time.LocalDate;
import excecoes.AnimalIndisponivelException;

public class SolicitacaoAdocao {

    private final Voluntario solicitante;
    private final Animal animal;
    private final LocalDate data;
    private StatusSolicitacao statusSolicitacao;

    public SolicitacaoAdocao(Voluntario solicitante , Animal animal) throws AnimalIndisponivelException {
        if(!animal.isDisponivelParaAdocao()) {
            throw new AnimalIndisponivelException("O animal " + animal.getNome() + " não está disponível para adoção.");
        }

        this.solicitante = solicitante;
        this.animal = animal;
        this.data = LocalDate.now();
        this.statusSolicitacao = StatusSolicitacao.PENDENTE;
        animal.marcarEmProcesso();
    }

    public Voluntario getSolicitante() { return this.solicitante; }
    public Animal getAnimal() { return this.animal; }
    public LocalDate getData() { return this.data; }
    public StatusSolicitacao getStatusSolicitacao() { return this.statusSolicitacao; }

    public void aprovar(Administrador responsavel) {
        this.statusSolicitacao = StatusSolicitacao.APROVADA;
        this.animal.marcarAdotado();
    }

    public void rejeitar(Administrador responsavel) {
        this.statusSolicitacao = StatusSolicitacao.REJEITADA;
        this.animal.marcarDisponivel();
    }

    public void registrarDevolucao() {
        this.statusSolicitacao = StatusSolicitacao.DEVOLVIDA;
        this.animal.marcarDisponivel();
    }

}