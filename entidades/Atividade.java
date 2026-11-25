package entidades;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import excecoes.VagasEsgotadasException;
import interfaces.Notificavel;
import util.Constantes;

public abstract class Atividade implements Notificavel {
    private String nome;
    private String descricao;
    private String local;
    private LocalDate data;
    private final List<Voluntario> inscritos = new ArrayList<>();

    public Atividade(String nome, String descricao, String local, LocalDate data ) {
        this.nome = nome;
        this.descricao = descricao;
        this.local = local;
        this.data = data;
    }

    public String getNome() { return this.nome; }
    public String getDescricao(){ return this.descricao; } 
    public String getLocal(){ return this.local; }
    public LocalDate getData() { return this.data; }

    public List<Voluntario> getInscritos(){ return new ArrayList<>(inscritos); }

    public abstract String getTipo();
    public abstract String getDetalhes();

    public void inscrever(Voluntario voluntario) throws VagasEsgotadasException {

       if(!inscritos.contains(voluntario)) {
        inscritos.add(voluntario);
        voluntario.registrarParticipacao(this);
       }
    }

    @Override
    public boolean deveNotificar() {
        LocalDate hoje = LocalDate.now();
        LocalDate limite = hoje.plusDays(Constantes.DIAS_ALERTA_EVENTO);
        return !this.data.isBefore(hoje) && !this.data.isAfter(limite);
    }

    @Override
    public String gerarMensagem() {
        return "Próximo evento: " + this.getTipo() + " - " + this.nome + " em " + this.data;
    }

    @Override
    public String toString() {
        return getTipo() + ": " + this.nome + " (" + this.data + ", " + this.local + ")";
    }

}