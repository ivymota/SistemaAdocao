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
    public Especie getEspecie() { return this.especie; }
    public String getRaca() { return this.raca; }
    public int getIdade() { return this.idade; }
    public Porte getPorte() { return this.porte; }
    public StatusAdocao getStatusAdocao() { return this.statusAdocao; }
    public EstadoSaude getEstadoSaude() { return this.estadoSaude; }
    public LocalDate getDataResgate() { return this.dataResgate; }
    public RegistroMedico getRegistroMedico() { return this.registroMedico; }
    
}
