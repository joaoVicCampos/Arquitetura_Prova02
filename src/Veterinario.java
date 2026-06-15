public class Veterinario implements Observador {
    private String nome;
    private String crmv;

    public Veterinario(String nome, String crmv) {
        this.nome = nome;
        this.crmv = crmv;
    }

    public String getNome() { return nome; }
    public String getCrmv() { return crmv; }

    @Override
    public void atualizar(String evento, Atendimento atendimento) {
        if (evento.equals("CANCELADO")) {
            System.out.println("[VETERINARIO " + nome + "] Atendimento cancelado - Animal: " +
                             atendimento.getAnimal().getNome() +
                             " | Tutor: " + atendimento.getTutor().getNome());
        }
    }
}
