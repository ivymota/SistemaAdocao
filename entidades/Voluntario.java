package entidades;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import util.Constantes;

public class Voluntario extends Usuario {
    private final List<Atividade> historicoParticipacoes = new ArrayList<>();

    public Voluntario(String nome, String username, String senha) {
        super(nome, username, senha);

    }

    public List<Atividade> getHistoricoParticipacoes(){

        return new ArrayList<>(historicoParticipacoes);
    }

    public void registrarParticipacao(Atividade atividade) {

        if (!historicoParticipacoes.contains(atividade)) {
            historicoParticipacoes.add(atividade);
        }
    }

    /*Esse método vai definir se o voluntário está ativo ou inativo baseado em uma estipulação de um limite fixo, ou seja, vai procurar no histórico de participações, 
    se ao menos uma das atividades foi realizada dentro desse limite, então o voluntário é ativo. Esse método serve apenas para classificar*/
    
    public boolean isAtivo(){

        LocalDate limite = LocalDate.now().minusDays(Constantes.DIAS_PARA_INATIVIDADE); //Subtrai a data de hoje com o Limite(30 dias)

        for(Atividade atividade : historicoParticipacoes) {

            if(atividade.getData().isAfter(limite)) {
                return true;
            }
        }
    //Vai em todos as atividades do histórico e compara se alguma delas já passa de 30 dias 
        return false;
    }

    @Override
    public String getTipo() { return "Voluntário"; }

    @Override
    public void exibirMenu() {

        System.out.println("=== ÁREA DO VOLUNTÁRIO ===");
        System.out.println("1 - Visualizar Animais Disponíveis");
        System.out.println("2 - Solicitar Adoção");
        System.out.println("3 - Consultar Minhas Solicitações");
        System.out.println("4 - Participar de Eventos");
        System.out.println("5 - Histórico de Participações");
        System.out.println("6 - Notificações");
        System.out.println("0 - Sair");
    }
    
}
