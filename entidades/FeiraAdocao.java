package entidades;

import java.time.LocalDate;

public class FeiraAdocao extends Atividade {

    private final int quantidadeAnimais;

    public FeiraAdocao(String nome, String descricao, String local, LocalDate data, int quantidadeAnimais) {
        super(nome, descricao, local, data);

        this.quantidadeAnimais = quantidadeAnimais;
    }

    public int getQuantidadeAnimais() { return this.quantidadeAnimais; }

    @Override
    public String getDetalhes() {
        return "Número de animais expostos: " + this.quantidadeAnimais;
    }

    @Override
    public String getTipo() {
        return "Feira de Adoção";
    }





}
