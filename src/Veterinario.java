public class Veterinario extends Pessoa{
    private String CVI;
    private Especializacao especializacaoVet;

    public Veterinario(String nome, String CPF, String CVI, Especializacao especializacaoVet){
        super(nome, CPF);
        this.CVI = CVI;
        this.especializacaoVet = especializacaoVet;
    }

    public String getCVI() {
        return CVI;
    }
    public Especializacao getespecializacaoVet() {
        return especializacaoVet;
    }
}
