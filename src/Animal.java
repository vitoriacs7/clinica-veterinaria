public abstract class Animal {
    private String nome;
    private double peso;
    private int idade;
    private Tutor tutorResponsavel;

    public Animal(String nome, double peso, int idade, Tutor tutorResponsavel) {
        this.nome = nome;
        this.peso = peso;
        this.idade = idade;
        this.tutorResponsavel = tutorResponsavel;
    }

    public String getnome() {
        return nome;
    }

    public void setnome(String nome) {
        this.nome = nome;
    }

    public double getpeso() {
        return peso;
    }

    public void setpeso(double peso) {
        this.peso = peso;
    }

    public int getidade() {
        return idade;
    }

    public void setidade(int idade) {
        this.idade = idade;
    }

    public Tutor gettutorResponsavel() {
        return tutorResponsavel;
    }
    
    public abstract double ValorConsulta(MotivoConsulta m);
}
