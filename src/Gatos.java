import java.util.List;

public class Gatos extends Domesticos implements Vacinar, Internacao{

    public Gatos(String nome, double peso, int idade, Tutor tutorResponsavel, List<Vacina> historicoVacinacao,
            String raca, Porte porteAnimal) {
        super(nome, peso, idade, tutorResponsavel, historicoVacinacao, raca, porteAnimal);
    }

    @Override
    public void RegistrarVacina(Veterinario vet, Vacina vac) {
        this.gethistoricoVacinacao().add(vac);
    }

    @Override
    public double CalcularDiaria() {
        return 50.00;
    }

    @Override
    public Animal getanimal() {
        return this;
    }
    
    @Override
    public double ValorConsulta(MotivoConsulta m) {
         double valor = 90;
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
                switch (getporteAnimal()) {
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
