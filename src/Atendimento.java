import java.util.ArrayList;
import java.util.List;

public class Atendimento {
    private Animal animal;
    private ServicoVeterinario servico;
    private SituacaoAtendimento situacao;
    private List<Observador> observadores;
    private CalculadoraValor calculadoraValor;

    public Atendimento(Animal animal, ServicoVeterinario servico) {
        this.animal = animal;
        this.servico = servico;
        this.situacao = new AgendadoState();
        this.observadores = new ArrayList<>();
        // Inicializa com valor base
        this.calculadoraValor = new ValorBase(servico.getValorBase(), servico.getNome());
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

    public void setCalculadoraValor(CalculadoraValor calculadora) {
        this.calculadoraValor = calculadora;
    }

    public double calcularValorFinal() {
        // Mantém compatibilidade com código antigo (desconto para animal adotado)
        if (calculadoraValor.getClass().getSimpleName().equals("ValorBase") && animal.isAdotado()) {
            return servico.getValorBase() * 0.90;
        }
        return calculadoraValor.calcular();
    }

    public String getDetalhamentoValor() {
        return calculadoraValor.getDescricao() + "\n= Total: R$ " +
               String.format("%.2f", calculadoraValor.calcular());
    }

    public Tutor getTutor()                { return animal.getTutor(); }
    public Animal getAnimal()              { return animal; }
    public ServicoVeterinario getServico() { return servico; }
}
