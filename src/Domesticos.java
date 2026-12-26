import java.util.ArrayList;
import java.util.List;

public class Domesticos extends Animal{
    private List<Vacina> historicoVacinacao = new ArrayList<Vacina>();
    private String raca;
    private Porte porteAnimal;

    public Domesticos(String nome, double peso, int idade, Tutor tutorResponsavel, List<Vacina> historicoVacinacao,
            String raca, Porte porteAnimal) {
        super(nome, peso, idade, tutorResponsavel);
        this.historicoVacinacao = historicoVacinacao;
        this.raca = raca;
        this.porteAnimal = porteAnimal;
    }

    public List<Vacina> gethistoricoVacinacao() {
        return historicoVacinacao;
    }
    public String getraca() {
        return raca;
    }
    public Porte getporteAnimal() {
        return porteAnimal;
    }
    
    @Override
    public double ValorConsulta(MotivoConsulta m) {
         double valor = 80;
        switch (m) {
            case CHEKUP:
                valor *= 1.1;
                break;
            case RETORNO:
                valor *= 1.2;  
                break;
            case EMERGENCIA:
                valor *= 1.3; 
                break;
            default:
                break;
        }
        switch (porteAnimal) {
            case PEQUENO:
                break;
            case MEDIO: 
                valor *= 1.1;
                break;
            case GRANDE:
                valor *= 1.2;
                break;
            default:
                break;
        }
        
        return valor;
    }
}
