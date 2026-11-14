package entidades;

import java.util.ArrayList;
import java.util.List;

import excecoes.VacinaDuplicadaException;

public class RegistroMedico {

    private final List<Atendimento> atendimentos = new ArrayList<>();
    private final List<Vacina> vacinas = new ArrayList<>();
    private final List<Medicamento> medicamentos = new ArrayList<>();

    public List<Atendimento> getAtendimentos() { return new ArrayList<>(atendimentos); }
    public List<Vacina> getVacinas() { return new ArrayList<>(vacinas); }
    public List<Medicamento> getMedicamentos() { return new ArrayList<>(medicamentos); }

    public void registrarAtendimento(Veterinario responsavel, Atendimento atendimento) {
        atendimentos.add(atendimento);
    }

    public void registrarVacina(Veterinario responsavel, Vacina vacina) throws VacinaDuplicadaException {
        for(Vacina v : vacinas) {
            if(v.getNome().equals(vacina.getNome()) && v.getData().equals(vacina.getData())) {
                throw new VacinaDuplicadaException("Vacina duplicada!");
            }
        }

        vacinas.add(vacina);
    }

    public void registrarMedicamento(Veterinario responsavel, Medicamento medicamento) {
        medicamentos.add(medicamento);
    }

}
