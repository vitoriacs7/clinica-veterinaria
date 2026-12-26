import java.sql.Date;

public class Consulta {
    private Date data;
    private Veterinario veterinarioResponsavel;
    private Animal animalConsultado;
    private MotivoConsulta motivo;
    
    public Consulta(Date data, Veterinario veterinarioResponsavel, Animal animalConsultado, MotivoConsulta motivo) {
        this.data = data;
        this.veterinarioResponsavel = veterinarioResponsavel;
        this.animalConsultado = animalConsultado;
        this.motivo = motivo;
    }

    public Animal getanimalConsultado() {
        return animalConsultado;
    }
    public Date getdata() {
        return data;
    }
    public MotivoConsulta getmotivo() {
        return motivo;
    }
    public Veterinario getveterinarioResponsavel() {
        return veterinarioResponsavel;
    }
    
    public double Valor(){
        return animalConsultado.ValorConsulta(motivo);
    }
    
}
