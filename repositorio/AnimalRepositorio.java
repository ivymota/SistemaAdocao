package repositorio;


import excecoes.*;
import entidades.Animal;
import entidades.Especie;
import entidades.StatusAdocao;
import java.util.ArrayList;
import java.util.List;

public class AnimalRepositorio {

    private final List<Animal> animais = new ArrayList<>();

    public void adicionar(Animal animal) {
        this.animais.add(animal);
    }

    public Animal buscarPorId(int id) throws EntidadeNaoEncontradaException {
        
        for(Animal a : animais ) {
            if(a.getId() == id) {
                return a;
            }
        }

        throw new EntidadeNaoEncontradaException("Animal não encontrado");
    }

    public void remover(Animal animal) throws RemocaoNaoPermitidaException {

        for(Animal a : animais) {
            if(a.getStatusAdocao() == StatusAdocao.ADOTADO) {
                throw new RemocaoNaoPermitidaException("Animal adotado não pode ser removido do histórico.");
            }
        }

        animais.remove(animal);
    }

    public List<Animal> listarTodos() {
        return new ArrayList<>(animais);
    }

    public List<Animal> listarDisponiveis() {
        List<Animal> resultado = new ArrayList<>();

        for(Animal a : animais) {
            if(a.isDisponivelParaAdocao()) {
                resultado.add(a);
            }
        }
        
        return resultado;
    }

    public List<Animal> listarPorEspecie(Especie especie) {
        List<Animal> resultado = new ArrayList<>();

        for(Animal a : animais) {
            if(a.getEspecie() == especie) {
                resultado.add(a);
            }
        }

        return resultado;
    }

    public List<Animal> buscarPorNome(String nome) {
        List<Animal> resultado = new ArrayList<>();

        for (Animal a : animais) {
            if (a.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultado.add(a);
            }
        }
        return resultado;
    }

}
