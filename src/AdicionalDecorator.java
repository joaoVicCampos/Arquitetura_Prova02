public abstract class AdicionalDecorator implements CalculadoraValor {
    protected CalculadoraValor calculadora;

    public AdicionalDecorator(CalculadoraValor calculadora) {
        this.calculadora = calculadora;
    }

    @Override
    public double calcular() {
        return calculadora.calcular();
    }

    @Override
    public String getDescricao() {
        return calculadora.getDescricao();
    }
}

