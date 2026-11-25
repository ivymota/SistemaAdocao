package entidades;

import java.time.LocalDate;
public class Animal {

    private static int proximoId = 1; //Inicialização do id de cada animal

    private final int id; //assim que inicializa não pode mais mudar
    private String nome;
    private Especie especie; //CÃO, GATO, OUTROS
    private String raca;
    private int idade;
    private Porte porte; //GRANDE, MÉDIO, PEQUENO
    private EstadoSaude estadoSaude; // SAUDÁVEL, EM TRATAMENTO, CRÍTICO
    private final LocalDate dataResgate;
    private StatusAdocao statusAdocao; // DISPONÍVEL, EM PROCESSO, ADOTADO

    private final RegistroMedico registroMedico = new RegistroMedico(); //Criando um relacionamento entre classes
    //O animal nunca troca de prontuário, só adiciona coisas dentro dele, por isso é final
    //Registro médico é dependente do Animal

    public Animal(String nome, Especie especie, String raca, int idade,
                  Porte porte, LocalDate dataResgate) {
        this.id = proximoId++;
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.porte = porte;
        this.dataResgate = dataResgate;
        this.estadoSaude = EstadoSaude.SAUDAVEL;
        this.statusAdocao = StatusAdocao.DISPONIVEL;
    }

    public int getId() { return this.id; }

    public String getNome() { return this.nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Especie getEspecie() { return this.especie; }

    public String getRaca() { return this.raca; }
    public void setRaca(String raca) { this.raca = raca; }

    public int getIdade() { return this.idade; }
    public void setIdade(int idade) {
        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa.");
        }
        this.idade = idade;
    }
    
    public Porte getPorte() { return this.porte; }
    public void setPorte(Porte porte) { this.porte = porte; }

    public StatusAdocao getStatusAdocao() { return this.statusAdocao; }
    public EstadoSaude getEstadoSaude() { return this.estadoSaude; }
    public LocalDate getDataResgate() { return this.dataResgate; }
    public RegistroMedico getRegistroMedico() { return this.registroMedico; }

    public boolean isDisponivelParaAdocao() {
        return this.statusAdocao == StatusAdocao.DISPONIVEL
            && this.estadoSaude != EstadoSaude.CRITICO; 

    }

    //métods que atualizam o status
    /* Vão ser usados no sistema de solicitar a adoção, são melhores para legibilidade e proteção das regras de negócio */
    
    public void marcarAdotado() {
        if (this.statusAdocao != StatusAdocao.EM_PROCESSO) {
            throw new IllegalStateException("Apenas animais em processo de adoção podem ser adotados");
        }
        this.statusAdocao = StatusAdocao.ADOTADO;
    }

    public void marcarEmProcesso() {
        if (this.statusAdocao != StatusAdocao.DISPONIVEL) {
            throw new IllegalStateException("Apenas animais disponíveis podem entrar em processo de adoção");
        }
        this.statusAdocao = StatusAdocao.EM_PROCESSO;
    }

    public void marcarDisponivel() throws IllegalStateException {
        if (this.statusAdocao == StatusAdocao.DISPONIVEL) {
        throw new IllegalStateException("O animal já está disponível.");
        }
        this.statusAdocao = StatusAdocao.DISPONIVEL;
    }

    public void atualizarEstadoSaude(EstadoSaude novoEstado, Veterinario responsavel) {
        this.estadoSaude = novoEstado;
    }

    @Override
    public String toString() {
        return this.id + " | " + this.nome + " | " + this.especie.getDescricao()
         + " | " + this.idade + " anos | " + this.statusAdocao;
    }
}
