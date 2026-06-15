public class ServicoBanhoPosConsulta extends AdicionalDecorator {
    private static final double VALOR_BANHO = 30.0;

    public ServicoBanhoPosConsulta(CalculadoraValor calculadora) {
        super(calculadora);
    }

    @Override
    public double calcular() {
        return calculadora.calcular() + VALOR_BANHO;
    }

    @Override
    public String getDescricao() {
        return calculadora.getDescricao() + "\n  + Serviço de banho pós-consulta: +R$ " +
               String.format("%.2f", VALOR_BANHO);
    }
}

