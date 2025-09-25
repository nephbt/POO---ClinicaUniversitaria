public class Paciente  {
    private String nome;
    private int idade;
    private boolean urgente;

    public Paciente(String nome, int idade, boolean urgente) {
        this.nome = nome;
        this.idade = idade;
        this.urgente = urgente;
    }

    public Paciente(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return "Paciente{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                ", urgente=" + urgente +
                '}';
    }

    public boolean isPrioritario(){
        return idade >= 60 || urgente;
    }
}
