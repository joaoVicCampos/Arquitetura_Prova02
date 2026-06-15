public class DecoratorTest {

    public static void main(String[] args) {
        System.out.println("=== TESTES DO SISTEMA DE ACRÉSCIMOS E DESCONTOS (DECORATOR PATTERN) ===\n");

        testeValorBaseSimples();
        System.out.println("\n" + "=".repeat(70) + "\n");

        testeDescontoAnimalAdotado();
        System.out.println("\n" + "=".repeat(70) + "\n");

        testeTaxaAtendimentoDomiciliar();
        System.out.println("\n" + "=".repeat(70) + "\n");

        testeServicoBanhoPosConsulta();
        System.out.println("\n" + "=".repeat(70) + "\n");

        testeMultiplasRegrasCombinadas1();
        System.out.println("\n" + "=".repeat(70) + "\n");

        testeMultiplasRegrasCombinadas2();
        System.out.println("\n" + "=".repeat(70) + "\n");

        testeTodasAsRegrasCombinadas();
        System.out.println("\n" + "=".repeat(70) + "\n");

        System.out.println("=== TESTES CONCLUÍDOS ===");
    }

    static void testeValorBaseSimples() {
        System.out.println("[TESTE 1] Valor base sem adicionais:");

        Tutor tutor = new Tutor("João Silva", "11999999999", "joao@email.com");
        Animal animal = new Animal("Max", "Cachorro", "Golden", tutor, false);
        Veterinario vet = new Veterinario("Dr. Carlos", "CRMV-12345");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 150.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);

        CalculadoraValor calculadora = new ValorBase(150.0, "Consulta");
        atendimento.setCalculadoraValor(calculadora);

        System.out.println(atendimento.getDetalhamentoValor());
        System.out.println("\nValor final: R$ " + String.format("%.2f", atendimento.calcularValorFinal()));
        assertEquals(150.0, atendimento.calcularValorFinal(), "Valor deve ser R$ 150,00");
    }

    static void testeDescontoAnimalAdotado() {
        System.out.println("[TESTE 2] Desconto para animal adotado (10%):");

        Tutor tutor = new Tutor("Maria Santos", "11988888888", "maria@email.com");
        Animal animal = new Animal("Rex", "Cachorro", "Vira-lata", tutor, true);
        Veterinario vet = new Veterinario("Dra. Ana", "CRMV-67890");
        ServicoVeterinario servico = new ServicoVeterinario("Vacinação", 100.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);

        CalculadoraValor calculadora = new ValorBase(100.0, "Vacinação");
        calculadora = new DescontoAnimalAdotado(calculadora);
        atendimento.setCalculadoraValor(calculadora);

        System.out.println(atendimento.getDetalhamentoValor());
        System.out.println("\nValor final: R$ " + String.format("%.2f", atendimento.calcularValorFinal()));
        assertEquals(90.0, atendimento.calcularValorFinal(), "Valor deve ser R$ 90,00 (10% desconto)");
    }

    static void testeTaxaAtendimentoDomiciliar() {
        System.out.println("[TESTE 3] Taxa de atendimento domiciliar (+R$ 50,00):");

        Tutor tutor = new Tutor("Pedro Lima", "11977777777", "pedro@email.com");
        Animal animal = new Animal("Bob", "Gato", "Persa", tutor, false);
        Veterinario vet = new Veterinario("Dr. Roberto", "CRMV-11111");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 150.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);

        CalculadoraValor calculadora = new ValorBase(150.0, "Consulta");
        calculadora = new TaxaAtendimentoDomiciliar(calculadora);
        atendimento.setCalculadoraValor(calculadora);

        System.out.println(atendimento.getDetalhamentoValor());
        System.out.println("\nValor final: R$ " + String.format("%.2f", atendimento.calcularValorFinal()));
        assertEquals(200.0, atendimento.calcularValorFinal(), "Valor deve ser R$ 200,00 (150 + 50)");
    }

    static void testeServicoBanhoPosConsulta() {
        System.out.println("[TESTE 4] Serviço de banho pós-consulta (+R$ 30,00):");

        Tutor tutor = new Tutor("Ana Costa", "11966666666", "ana@email.com");
        Animal animal = new Animal("Mel", "Cachorro", "Poodle", tutor, false);
        Veterinario vet = new Veterinario("Dr. Paulo", "CRMV-22222");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 150.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);

        CalculadoraValor calculadora = new ValorBase(150.0, "Consulta");
        calculadora = new ServicoBanhoPosConsulta(calculadora);
        atendimento.setCalculadoraValor(calculadora);

        System.out.println(atendimento.getDetalhamentoValor());
        System.out.println("\nValor final: R$ " + String.format("%.2f", atendimento.calcularValorFinal()));
        assertEquals(180.0, atendimento.calcularValorFinal(), "Valor deve ser R$ 180,00 (150 + 30)");
    }

    static void testeMultiplasRegrasCombinadas1() {
        System.out.println("[TESTE 5] Desconto adotado + Atendimento domiciliar:");
        System.out.println("(150 * 0.90 = 135) + 50 = R$ 185,00");

        Tutor tutor = new Tutor("Carla Oliveira", "11955555555", "carla@email.com");
        Animal animal = new Animal("Thor", "Cachorro", "Pitbull", tutor, true);
        Veterinario vet = new Veterinario("Dr. Marcos", "CRMV-33333");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 150.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);

        CalculadoraValor calculadora = new ValorBase(150.0, "Consulta");
        calculadora = new DescontoAnimalAdotado(calculadora);
        calculadora = new TaxaAtendimentoDomiciliar(calculadora);
        atendimento.setCalculadoraValor(calculadora);

        System.out.println(atendimento.getDetalhamentoValor());
        System.out.println("\nValor final: R$ " + String.format("%.2f", atendimento.calcularValorFinal()));
        assertEquals(185.0, atendimento.calcularValorFinal(), "Valor deve ser R$ 185,00");
    }

    static void testeMultiplasRegrasCombinadas2() {
        System.out.println("[TESTE 6] Atendimento domiciliar + Banho pós-consulta:");
        System.out.println("150 + 50 + 30 = R$ 230,00");

        Tutor tutor = new Tutor("Bruno Alves", "11944444444", "bruno@email.com");
        Animal animal = new Animal("Luna", "Gato", "Siamês", tutor, false);
        Veterinario vet = new Veterinario("Dra. Julia", "CRMV-44444");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 150.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);

        CalculadoraValor calculadora = new ValorBase(150.0, "Consulta");
        calculadora = new TaxaAtendimentoDomiciliar(calculadora);
        calculadora = new ServicoBanhoPosConsulta(calculadora);
        atendimento.setCalculadoraValor(calculadora);

        System.out.println(atendimento.getDetalhamentoValor());
        System.out.println("\nValor final: R$ " + String.format("%.2f", atendimento.calcularValorFinal()));
        assertEquals(230.0, atendimento.calcularValorFinal(), "Valor deve ser R$ 230,00");
    }

    static void testeTodasAsRegrasCombinadas() {
        System.out.println("[TESTE 7] TODAS as regras combinadas:");
        System.out.println("(150 * 0.90 = 135) + 50 + 30 = R$ 215,00");

        Tutor tutor = new Tutor("Fernanda Silva", "11933333333", "fernanda@email.com");
        Animal animal = new Animal("Pipoca", "Cachorro", "Shih-tzu", tutor, true);
        Veterinario vet = new Veterinario("Dr. Eduardo", "CRMV-55555");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 150.0, vet);
        Atendimento atendimento = new Atendimento(animal, servico);

        // Aplicar todas as regras
        CalculadoraValor calculadora = new ValorBase(150.0, "Consulta");
        calculadora = new DescontoAnimalAdotado(calculadora);
        calculadora = new TaxaAtendimentoDomiciliar(calculadora);
        calculadora = new ServicoBanhoPosConsulta(calculadora);
        atendimento.setCalculadoraValor(calculadora);

        System.out.println(atendimento.getDetalhamentoValor());
        System.out.println("\nValor final: R$ " + String.format("%.2f", atendimento.calcularValorFinal()));
        assertEquals(215.0, atendimento.calcularValorFinal(), "Valor deve ser R$ 215,00");
    }

    static void assertEquals(double esperado, double atual, String mensagem) {
        if (Math.abs(esperado - atual) < 0.01) {
            System.out.println("✓ PASSOU: " + mensagem);
        } else {
            System.out.println("✗ FALHOU: " + mensagem);
            System.out.println("  Esperado: R$ " + String.format("%.2f", esperado));
            System.out.println("  Obtido: R$ " + String.format("%.2f", atual));
        }
    }
}

