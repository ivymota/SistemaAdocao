package entidades;

public enum EstadoSaude {
    SAUDAVEL(1, "Saudável"), 
    EM_TRATAMENTO(2, "Em tratamento"),
    CRITICO(3, "Crítico");

    private final int codigo;
    private final String descricao;

    EstadoSaude(int codigo, String descricao) {

        this.codigo = codigo;
        this.descricao = descricao;  
    }

    public int getCodigo(){ return this.codigo; }
    public String getDescricao(){ return this.descricao; }
}
