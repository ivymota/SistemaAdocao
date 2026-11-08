package entidades;

import java.time.LocalDate;

public class EventoBeneficente extends Atividade {
    private final double metaArrecadacao;

    public EventoBeneficente (String nome, String descricao, String local, LocalDate data, double metaArrecadacao) {
        super(nome, descricao, local, data);

        this.metaArrecadacao = metaArrecadacao;
    }

    public double getMetaArrecadacao(){ return this.metaArrecadacao; }

    @Override
    public String getDetalhes() {
        return "Meta de Arrecadação: " + this.metaArrecadacao;
    }

    @Override
    public String getTipo() {
        return "Evento Beneficente";
    }

}
