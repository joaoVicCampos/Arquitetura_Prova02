public class ObservadorTest {

    public static void main(String[] args) {
        System.out.println("=== TESTES DO SISTEMA DE AVISOS AUTOMÁTICOS (OBSERVER PATTERN) ===\n");

        testeAvisoTutorQuandoIniciado();
        System.out.println();

        testeAvisoVeterinarioQuandoCancelado();
        System.out.println();

        testeAvisoRecepcaoQuandoFinalizado();
        System.out.println();

        testeMultiplosObservadoresCombinados();
        System.out.println();

        System.out.println("=== TESTES CONCLUÍDOS ===");
    }

    static void testeAvisoTutorQuandoIniciado() {
        System.out.println("[TESTE] Tutor deve ser avisado quando atendimento é iniciado:");
        Tutor tutor = new Tutor("Maria Silva", "11999990000", "maria@email.com");
        Animal animal = new Animal("Rex", "Cachorro", "Labrador", tutor, false);
        Veterinario vet = new Veterinario("Dr. Carlos", "CRMV-12345");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 150.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);

        // Registrar tutor como observador
        atendimento.adicionarObservador(tutor);

        // Iniciar atendimento (deve notificar o tutor)
        atendimento.iniciar();
    }

    static void testeAvisoVeterinarioQuandoCancelado() {
        System.out.println("[TESTE] Veterinário deve ser avisado quando atendimento é cancelado:");
        Tutor tutor = new Tutor("João Santos", "11988880000", "joao@email.com");
        Animal animal = new Animal("Miau", "Gato", "Persa", tutor, true);
        Veterinario vet = new Veterinario("Dra. Ana", "CRMV-67890");
        ServicoVeterinario servico = new ServicoVeterinario("Vacina", 80.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);

        // Registrar veterinário como observador
        atendimento.adicionarObservador(vet);

        // Cancelar atendimento (deve notificar o veterinário)
        atendimento.cancelar();
    }

    static void testeAvisoRecepcaoQuandoFinalizado() {
        System.out.println("[TESTE] Recepção deve ser avisada quando atendimento é finalizado:");
        Tutor tutor = new Tutor("Pedro Lima", "11977770000", "pedro@email.com");
        Animal animal = new Animal("Bob", "Cachorro", "Beagle", tutor, false);
        Veterinario vet = new Veterinario("Dr. Roberto", "CRMV-11111");
        ServicoVeterinario servico = new ServicoVeterinario("Cirurgia", 500.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);
        Recepcao recepcao = new Recepcao("Fernanda");

        // Registrar recepção como observadora
        atendimento.adicionarObservador(recepcao);

        // Iniciar e finalizar atendimento (deve notificar apenas ao finalizar)
        atendimento.iniciar();
        atendimento.finalizar();
    }

    static void testeMultiplosObservadoresCombinados() {
        System.out.println("[TESTE] Múltiplos observadores devem ser notificados em diferentes eventos:");
        Tutor tutor = new Tutor("Carla Souza", "11966660000", "carla@email.com");
        Animal animal = new Animal("Pipoca", "Coelho", "Angorá", tutor, true);
        Veterinario vet = new Veterinario("Dr. Paulo", "CRMV-22222");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 120.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);
        Recepcao recepcao = new Recepcao("Julia");

        // Registrar todos como observadores
        atendimento.adicionarObservador(tutor);
        atendimento.adicionarObservador(vet);
        atendimento.adicionarObservador(recepcao);

        System.out.println("  >> Iniciando atendimento (tutor deve ser notificado):");
        atendimento.iniciar();

        System.out.println("  >> Finalizando atendimento (recepção deve ser notificada):");
        atendimento.finalizar();
    }
}

