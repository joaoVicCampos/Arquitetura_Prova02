public class AgendadoState implements SituacaoAtendimento {

    @Override
    public void iniciar(Atendimento a) {
        a.setSituacao(new EmAtendimentoState());
    }

    @Override
    public void finalizar(Atendimento a) {
        throw new IllegalStateException("Atendimento agendado não pode ser finalizado diretamente.");
    }

    @Override
    public void cancelar(Atendimento a) {
        a.setSituacao(new CanceladoState());
        a.notificarObservadores("CANCELADO");
    }

    @Override
    public String getNome() { return "Agendado"; }
}
