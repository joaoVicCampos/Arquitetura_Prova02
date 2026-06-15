import java.util.ArrayList;
import java.util.List;

public class Atendimento {
    private Animal animal;
    private ServicoVeterinario servico;
    private SituacaoAtendimento situacao;
    private List<Observador> observadores;

    public Atendimento(Animal animal, ServicoVeterinario servico) {
        this.animal = animal;
        this.servico = servico;
        this.situacao = new AgendadoState();
        this.observadores = new ArrayList<>();
    }

    public void iniciar()   { situacao.iniciar(this); }
    public void finalizar() { situacao.finalizar(this); }
    public void cancelar()  { situacao.cancelar(this); }

    public void setSituacao(SituacaoAtendimento situacao) { this.situacao = situacao; }
    public SituacaoAtendimento getSituacao()              { return situacao; }

    public void adicionarObservador(Observador observador) {
        observadores.add(observador);
    }

    public void removerObservador(Observador observador) {
        observadores.remove(observador);
    }

    public void notificarObservadores(String evento) {
        for (Observador observador : observadores) {
            observador.atualizar(evento, this);
        }
    }

    public double calcularValorFinal() {
        double valor = servico.getValorBase();
        if (animal.isAdotado()) valor *= 0.90;
        return valor;
    }

    public Tutor getTutor()                { return animal.getTutor(); }
    public Animal getAnimal()              { return animal; }
    public ServicoVeterinario getServico() { return servico; }
}
