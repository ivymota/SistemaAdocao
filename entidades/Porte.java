package entidades;

public enum Porte {
    GRANDE(1, "Grande"), 
    MEDIO(2, "Médio"),
    PEQUENO(3, "Pequeno");

    private final int codigo;
    private final String descricao;

    Porte(int codigo, String descricao) {

        this.codigo = codigo;
        this.descricao = descricao;  
    }

    public int getCodigo(){ return this.codigo; }
    public String getDescricao(){ return this.descricao; }

}
