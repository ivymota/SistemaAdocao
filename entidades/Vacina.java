package entidades;

import java.time.LocalDate;
import util.Constantes;

public class Vacina {

    private final String nome;
    private final LocalDate data;
    private final LocalDate proximaDose;
    private final Veterinario veterinario;

    public Vacina(String nome, LocalDate data, LocalDate proximaDose, Veterinario veterinario) {
        this.nome = nome;
        this.data = data;
        this.proximaDose = proximaDose;
        this.veterinario = veterinario;
    }

    public String getNome() { return this.nome; }
    public LocalDate getData() { return this.data; }
    public LocalDate getProximaDose() { return this.proximaDose; }
    public Veterinario getVeterinario() { return this.veterinario; }

    public boolean isProximaDoseProxima() {
        LocalDate limite = LocalDate.now().plusDays(Constantes.DIAS_ALERTA_VACINA);
        return !proximaDose.isAfter(limite);
    }
}