public class Silvestres extends Animal{
    private String habitatNatural;

    public Silvestres(String nome, double peso, int idade, Tutor tutorResponsavel, String habitatNatural) {
        super(nome, peso, idade, tutorResponsavel);
        this.habitatNatural = habitatNatural;
    }

    public String getHabitatNatural() {
        return habitatNatural;
    }

    @Override
    public double ValorConsulta(MotivoConsulta m) {
         double valor = 150;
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
        return valor;
    }
    
}
