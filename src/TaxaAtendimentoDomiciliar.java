public class TaxaAtendimentoDomiciliar extends AdicionalDecorator {
    private static final double TAXA = 50.0;

    public TaxaAtendimentoDomiciliar(CalculadoraValor calculadora) {
        super(calculadora);
    }

    @Override
    public double calcular() {
        return calculadora.calcular() + TAXA;
    }

    @Override
    public String getDescricao() {
        return calculadora.getDescricao() + "\n  + Taxa atendimento domiciliar: +R$ " + 
               String.format("%.2f", TAXA);
    }
}

