import java.sql.Date;

public class Internar {
    private Internacao internado;
    private Veterinario vet;
    private int dias;
    private Date data;    //data do inicio da internacao

    public Internar(Internacao internado, Veterinario vet, int dias, Date data) {
        this.internado = internado;
        this.vet = vet;
        this.dias = dias;
        this.data = data;
    }

    public Internacao getinternado() {
        return internado;
    }
    public Veterinario getvet() {
        return vet;
    }
    public void setvet(Veterinario vet) {
        this.vet = vet;
    }
    public int getdias() {
        return dias;
    }
    public void setdias(int dias) {
        this.dias = dias;
    }
    public Date getdata() {
        return data;
    }

    //calcula o valor de acordo com os dias
    public double Valor() {
        return internado.CalcularDiaria() * dias;
    }
    
}
