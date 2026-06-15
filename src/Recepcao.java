public class Recepcao implements Observador {
    private String nome;

    public Recepcao(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String evento, Atendimento atendimento) {
        if (evento.equals("FINALIZADO")) {
            System.out.println("[RECEPCAO " + nome + "] Atendimento finalizado - Animal: " +
                             atendimento.getAnimal().getNome() +
                             " | Valor: R$ " + atendimento.calcularValorFinal());
        }
    }

    public String getNome() {
        return nome;
    }
}

