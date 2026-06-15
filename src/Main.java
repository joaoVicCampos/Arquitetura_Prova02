public class Main {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE ATENDIMENTO VETERINÁRIO - DEMONSTRAÇÃO      ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");

        exemploCompleto();
    }

    static void exemploCompleto() {
        // Criar entidades
        System.out.println("📋 CRIANDO ATENDIMENTO...\n");

        Tutor tutor = new Tutor("Maria Silva", "11 99999-9999", "maria@email.com");
        Animal animal = new Animal("Rex", "Cachorro", "Vira-lata (Adotado)", tutor, true);
        Veterinario veterinario = new Veterinario("Dra. Ana Paula", "CRMV-12345");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta + Vacinas", 150.0, veterinario);
        Recepcao recepcao = new Recepcao("Fernanda");

        Atendimento atendimento = new Atendimento(animal, servico);

        // Registrar observadores
        atendimento.adicionarObservador(tutor);
        atendimento.adicionarObservador(veterinario);
        atendimento.adicionarObservador(recepcao);

        // Configurar cálculo de valor com decorators
        CalculadoraValor calculadora = new ValorBase(150.0, "Consulta + Vacinas");
        calculadora = new DescontoAnimalAdotado(calculadora);      // -10%
        calculadora = new TaxaAtendimentoDomiciliar(calculadora);  // +R$50
        calculadora = new ServicoBanhoPosConsulta(calculadora);    // +R$30
        atendimento.setCalculadoraValor(calculadora);

        System.out.println("👤 Tutor: " + tutor.getNome());
        System.out.println("🐕 Animal: " + animal.getNome() + " (" + animal.getEspecie() + " - " + animal.getRaca() + ")");
        System.out.println("👨‍⚕️ Veterinário: " + veterinario.getNome() + " - " + veterinario.getCrmv());
        System.out.println("💉 Serviço: " + servico.getNome());
        System.out.println();

        // Mostrar detalhamento do valor
        System.out.println("💰 DETALHAMENTO DO VALOR:");
        System.out.println(atendimento.getDetalhamentoValor());
        System.out.println();

        System.out.println("═".repeat(63));
        System.out.println("🔄 FLUXO DO ATENDIMENTO (State Pattern + Observer Pattern)");
        System.out.println("═".repeat(63));
        System.out.println();

        // Iniciar atendimento
        System.out.println("▶️  Iniciando atendimento...");
        System.out.println("   Estado: " + atendimento.getSituacao().getNome() + " → EmAtendimento");
        atendimento.iniciar();
        System.out.println();

        // Finalizar atendimento
        System.out.println("✅ Finalizando atendimento...");
        System.out.println("   Estado: " + atendimento.getSituacao().getNome() + " → Finalizado");
        atendimento.finalizar();
        System.out.println();

        System.out.println("═".repeat(63));
        System.out.println("✓ Demonstração concluída!");
        System.out.println();
        System.out.println("📚 Padrões de Projeto Utilizados:");
        System.out.println("   • State Pattern - Gerenciamento de estados do atendimento");
        System.out.println("   • Observer Pattern - Sistema de notificações automáticas");
        System.out.println("   • Decorator Pattern - Cálculo flexível de valores");
        System.out.println("═".repeat(63));
    }
}
