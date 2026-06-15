public class Tutor implements Observador {
    private String nome;
    private String telefone;
    private String email;

    public Tutor(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String getNome()     { return nome; }
    public String getTelefone() { return telefone; }
    public String getEmail()    { return email; }

    @Override
    public void atualizar(String evento, Atendimento atendimento) {
        if (evento.equals("INICIADO")) {
            System.out.println("[TUTOR " + nome + "] Atendimento iniciado para " + 
                             atendimento.getAnimal().getNome() + 
                             " com Dr(a). " + atendimento.getServico().getVeterinario().getNome());
        }
    }

    @Override
    public String toString() { return nome; }
}
