package entidades;

public enum StatusAdocao {
    DISPONIVEL(1, "Disponível"),
    EM_PROCESSO(2, "Em processo"),
    ADOTADO(3, "Adotado");

    private final int codigo;
    private final String descricao;

    StatusAdocao(int codigo, String descricao) {

        this.codigo = codigo;
        this.descricao = descricao;  
    }

    public int getCodigo(){ return this.codigo; }
    public String getDescricao(){ return this.descricao; }
}
