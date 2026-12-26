import java.sql.Date;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class Clinica {
    private List<Consulta> consultasRegistradas;
    private List<Tutor> clientesCadastrados;
    private List<Internar> internacoesRegistradas;

    public Clinica() {
        consultasRegistradas = new ArrayList<Consulta>();
        clientesCadastrados = new ArrayList<Tutor>();
        internacoesRegistradas = new ArrayList<Internar>();
    }

    //retorna o total do valor total da clinica arrecadado em um periodo
    public double TotalArrecadadoPeriodo(Date inicio, Date fim){
        double somaTotal = 0.0;
        for(Consulta C : consultasRegistradas){
            if(C.getdata().after(inicio) || C.getdata().before(fim)){
                somaTotal += C.Valor();
            }
        }
        return somaTotal;
    }

    //retorna o total de consultas em um periodo
    public double TotalConsultasPeriodo(Date inicio, Date fim){
        double somaTotal = 0.0;
        for(Consulta C : consultasRegistradas){
            if(C.getdata().after(inicio) || C.getdata().before(fim)){
                somaTotal++;
            }
        }
        return somaTotal;
    }

    //retorna o total de consultas geral
    public double TotalConsultas(){
        double somaTotal = 0.0;
        for(Consulta C : consultasRegistradas){
            somaTotal++;
        }
        return somaTotal;
    }

    //retorna o total de internacoes em um periodo
    public double TotalInternacoesPeriodo(Date inicio, Date fim){
        double somaTotal = 0.0;
        for(Internar i : internacoesRegistradas){
            if(i.getdata().after(inicio) || i.getdata().before(fim)){
                somaTotal++;
            }
        }
        return somaTotal;
    }

    //retorna o total de consultas geral
    public int TotalInternacoes(){
        int somaTotal = 0;
        for(Internar i : internacoesRegistradas){
                somaTotal++;        
        }
        return somaTotal;
    }

    //Registra uma nova consulta
    public void RegistrarConsulta(Veterinario vet, Animal a, MotivoConsulta m){

        //garante que os veterinarios so atendam sua especialidade
        if(!(vet.getespecializacaoVet() == Especializacao.ATENDE_DOMESTICO && a instanceof Silvestres) || !(vet.getespecializacaoVet() == Especializacao.ATENDE_SILVESTRE && a instanceof Domesticos) ){
            LocalDateTime localDateTime = LocalDateTime.now();
            Date data = Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
            Consulta C = new Consulta(data, vet, a, m);
            consultasRegistradas.add(C);
            System.out.println("Registro Realizado com sucesso!");
        }else{
            System.out.println("O veterinario nao pode realizar esse atendimento.");
        }

        
    }

    //Acessar historico do animal
    public void HistoricoAnimal(Animal a){
        System.out.println("===HISTORICO DO "+a.getnome()+"==");
        System.out.println("CONSULTAS:");
        for(Consulta C : consultasRegistradas){
            if(C.getanimalConsultado().equals(a)){
            System.out.println("Data: "+C.getdata()+ "\nVeterinario Responsavel: "+C.getveterinarioResponsavel()+"\nMotivo: "+C.getmotivo());
        }
        System.out.println("Internacoes");
        for(Internar I : internacoesRegistradas){
            if(I.getinternado().getanimal().equals(a)){
                System.out.println("Data de internacao: "+I.getdata()+ "\nVeterinario Responsavel: "+I.getvet()+ "\nDias internado: "+I.getdias());
            }
        }
    }
        
    }

    //Realiza uma internacao
    public void RealizarInternacao(Veterinario vet, Internacao i, int dias, Date data){
        Internar internar = new Internar(i, vet, dias, data);
        internacoesRegistradas.add(internar);
    }

    //exibe os animais que o veterinario ja atendeu
    public void AnimaisDoVet(Veterinario vet){
        System.out.println("Animais atendidos pelo Dr. "+vet.getnome());
        for(Consulta c : consultasRegistradas){
            if(c.getveterinarioResponsavel().equals(vet)){
                System.out.println("Nome: "+c.getanimalConsultado().getnome()+"\nData: "+c.getdata());
            }
        }
    }

    //Cadastra um novo cliente
    public void CadastrarCliente(Recepcionista r, Tutor t, Animal a){
        Tutor tutor = new Tutor(a.getnome(), t.getCPF(), t.gettelefone());
        clientesCadastrados.add(tutor);
    }

    //cadastra um novo animal ao tutor
    public void AdicionarAnimalTutor(Recepcionista r, Tutor t, Animal a){
        for(Tutor tutor : clientesCadastrados){
            if(tutor.equals(t)){
                t.getanimalResponsavel().add(a);
            }
        }
    }

}
