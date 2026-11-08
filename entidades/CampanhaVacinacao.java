package entidades;

import java.time.LocalDate;

public class CampanhaVacinacao extends Atividade {

    private final String vacinaAplicada;

    public CampanhaVacinacao (String nome, String descricao, String local, LocalDate data, String vacinaAplicada) {
        super(nome, descricao, local, data);

        this.vacinaAplicada = vacinaAplicada;
    }

    public String getVacinaAplicada(){ return this.vacinaAplicada; }

    @Override
    public String getDetalhes() {
        return "Vacina Aplicada: " + this.vacinaAplicada;
    }

    @Override
    public String getTipo() {
        return "Campanha de Vacinação";
    }

}
