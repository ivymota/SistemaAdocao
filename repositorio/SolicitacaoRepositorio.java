package repositorio;

import entidades.SolicitacaoAdocao;
import entidades.StatusSolicitacao;
import entidades.Voluntario;
import entidades.Animal;
import java.util.ArrayList;
import java.util.List;

public class SolicitacaoRepositorio {
    
    private final List<SolicitacaoAdocao> solicitacoes = new ArrayList<>();

    public void adicionar(SolicitacaoAdocao solicitacao) {
        solicitacoes.add(solicitacao);
    }

    public List<SolicitacaoAdocao> listarTodas() {
        return new ArrayList<>(solicitacoes);
    }

    public List<SolicitacaoAdocao> listarPorVoluntario(Voluntario voluntario) {

        List<SolicitacaoAdocao> resultado = new ArrayList<>();

        for(SolicitacaoAdocao s : solicitacoes) {
            if(s.getSolicitante() == voluntario) {
                resultado.add(s);
            }
        }

        return resultado;
    }

    public List<SolicitacaoAdocao> listarPorAnimal(Animal animal) {

        List<SolicitacaoAdocao> resultado = new ArrayList<>();

        for(SolicitacaoAdocao s : solicitacoes) {
            if(s.getAnimal() == animal) {
                resultado.add(s);
            }
        }

        return resultado;
    }

    public List<SolicitacaoAdocao> listarPendentes() {

        List<SolicitacaoAdocao> resultado = new ArrayList<>();

        for(SolicitacaoAdocao s : solicitacoes) {
            if(s.getStatusSolicitacao() == StatusSolicitacao.PENDENTE) {
                resultado.add(s);
            }
        }

        return resultado;
    }

    
}
