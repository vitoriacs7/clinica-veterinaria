public class Pessoa {
    private String nome;
    private String CPF;

    public Pessoa(String nome, String CPF){
        this.nome = nome;
        this.CPF = CPF;
    }

    public String getCPF() {
        return CPF;
    }

    public String getnome() {
        return nome;
    }
}
