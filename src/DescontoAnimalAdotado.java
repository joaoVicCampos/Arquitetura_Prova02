public class DescontoAnimalAdotado extends AdicionalDecorator {

    public DescontoAnimalAdotado(CalculadoraValor calculadora) {
        super(calculadora);
    }

    @Override
    public double calcular() {
        return calculadora.calcular() * 0.90; // 10% de desconto
    }

    @Override
    public String getDescricao() {
        return calculadora.getDescricao() + "\n  - Desconto animal adotado (10%): -R$ " + 
               String.format("%.2f", calculadora.calcular() * 0.10);
    }
}

