package entidades;

public enum TipoAtendimento {
    CONSULTA("Consulta"),
    CIRURGIA("Cirurgia"),
    TRATAMENTO("Tratamento");

    private final String descricao;

    TipoAtendimento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() { return descricao; }
}


