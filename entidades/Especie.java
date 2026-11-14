package entidades;

public enum Especie {
    CAO(1, "Cão"),
    GATO(2, "Gato"),
    OUTROS(3, "Outros" );

    private final int codigo;
    private final String descricao;

    Especie(int codigo, String descricao) {

        this.codigo = codigo;
        this.descricao = descricao;
    }

    public int getCodigo() { return codigo; }
    public String getDescricao() { return descricao; }

}
