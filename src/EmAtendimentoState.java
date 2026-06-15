public class EmAtendimentoState implements SituacaoAtendimento {

    @Override
    public void iniciar(Atendimento a) {
        throw new IllegalStateException("Atendimento já está em andamento.");
    }

    @Override
    public void finalizar(Atendimento a) {
        a.setSituacao(new FinalizadoState());
        a.notificarObservadores("FINALIZADO");
    }

    @Override
    public void cancelar(Atendimento a) {
        throw new IllegalStateException("Não é possível cancelar um atendimento em andamento.");
    }

    @Override
    public String getNome() { return "EmAtendimento"; }
}
