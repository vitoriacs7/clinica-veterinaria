import java.sql.Date;

public class Vacina{
    private Date data;
    private String nomeVacina;
    private Veterinario vetResponsavel;

    public Vacina(Date data, String nomeVacina, Veterinario vetResponsavel){
        this.data = data;
        this.nomeVacina = nomeVacina;
        this.vetResponsavel = vetResponsavel;
    }

    public Date getData() {
        return data;
    }
    public String getnomeVacina() {
        return nomeVacina;
    }
    public Veterinario getvetResponsavel() {
        return vetResponsavel;
    }
}