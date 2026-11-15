package repositorio;

import entidades.Atividade;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AtividadeRepositorio {

    private final List<Atividade> atividades = new ArrayList<>();

    public void adicionar(Atividade atividade) {
        atividades.add(atividade);
    }

    public List<Atividade> listarTodas() {
        return new ArrayList<>(atividades);
    }

    public List<Atividade> listarFuturas() {
        List<Atividade> resultado = new ArrayList<>();
        LocalDate hoje = LocalDate.now();

        for(Atividade a : atividades) {
            if (!a.getData().isBefore(hoje)) {
                resultado.add(a);
            }
        }
        

        return resultado;
    }

    public List<Atividade> buscarPorNome(String nome) {
        List<Atividade> resultado = new ArrayList<>();

        for (Atividade a : atividades) {
            if (a.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(a);
            }
        }
        return resultado;
    }
}
