public class Passaro extends Silvestres{
    private EspeciePassaro especie;

    public Passaro(String nome, double peso, int idade, Tutor tutorResponsavel, String habitatNatural,
            EspeciePassaro especie) {
        super(nome, peso, idade, tutorResponsavel, habitatNatural);
        this.especie = especie;
    }

    public EspeciePassaro getEspecie() {
        return especie;
    }

    @Override
    public double ValorConsulta(MotivoConsulta m) {
         double valor = 180;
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
                switch (getEspecie()) {
            case CALOPSITA:
                break;
            case PERIQUITO: 
                valor *= 1.1;
                break;
            case PAPAGAIO:
                valor *= 1.2;
                break;
            default:
                break;
        }
        
        return valor;
    }
    
}
