package entidades;

import java.time.LocalDate;

public class Atendimento {
    private final LocalDate data;
    private final TipoAtendimento tipo;
    private final String descricao;
    private final Veterinario veterinario;

    public Atendimento(LocalDate data, TipoAtendimento tipo, String descricao, Veterinario veterinario) {
        this.data = data;
        this.tipo = tipo;
        this.descricao = descricao;
        this.veterinario = veterinario;
    }

    public LocalDate getData() { return this.data; }
    public TipoAtendimento getTipo() { return this.tipo; }
    public String getDescricao() { return this.descricao; }
    public Veterinario getVeterinario() { return this.veterinario; }

    public String toString() {
        return this.data + " | " + this.tipo + " | " + this.descricao + " | Dr(a). " + veterinario.getNome();
    }



}
