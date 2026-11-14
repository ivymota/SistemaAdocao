package entidades;

import java.time.LocalDate;

public class Medicamento {

    private final String nome;
    private final String dose;
    private final LocalDate dataInicio;
    private final LocalDate dataFim;
    private final Veterinario veterinario;

    public Medicamento(String nome, String dose, LocalDate dataInicio, LocalDate dataFim, Veterinario veterinario) {
        this.nome = nome;
        this.dose = dose;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.veterinario = veterinario;
    }

    public String getNome() { return this.nome; }
    public String getDose() { return this.dose; }
    public LocalDate getDataInicio() { return this.dataInicio; }
    public LocalDate getDataFim() { return this.dataFim; }
    public Veterinario getVeterinario() { return this.veterinario; }

    public boolean isEmUso() {
        LocalDate hoje = LocalDate.now();
        return !hoje.isBefore(this.dataInicio) && !hoje.isAfter(this.dataFim);
    }

}
