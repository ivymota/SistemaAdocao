package entidades;

import java.time.LocalDate;
import excecoes.VagasEsgotadasException;

public class Multirao extends Atividade {

    private int vagasTotais;

    public Multirao(String nome, String descricao, String local, LocalDate data, int vagasTotais) {
        super(nome, descricao, local, data);

        this.vagasTotais = vagasTotais;
    }

    public int getVagasTotais() { return this.vagasTotais; }

    public int getVagasDisponiveis(){
        
        return this.vagasTotais - getInscritos().size();
    }

    @Override
    public void inscrever(Voluntario voluntario) throws VagasEsgotadasException {

        if(getVagasDisponiveis() <= 0){
            throw new VagasEsgotadasException("Vagas Esgotadas!");
        }

        super.inscrever(voluntario);
    }

    @Override
    public String getDetalhes() {
        return "Vagas disponíveis: " + getVagasDisponiveis() + " de " + vagasTotais;
    }

    @Override
    public String getTipo() {
        return "Multirão de Limpeza";
    }

}
