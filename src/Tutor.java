import java.util.ArrayList;
import java.util.List;

public class Tutor extends Pessoa {
    private String telefone;
    private List<Animal> animalResponsavel;

    public Tutor(String nome, String CPF, String telefone){
        super(nome, CPF);
        this.telefone = telefone;
        this.animalResponsavel = new ArrayList<Animal>();
    }
    
    public List<Animal> getanimalResponsavel() {
        return animalResponsavel;
    }
    public String gettelefone() {
        return telefone;
    }
}
