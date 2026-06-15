public class ValorBase implements CalculadoraValor {
    private double valorBase;
    private String descricao;

    public ValorBase(double valorBase, String descricao) {
        this.valorBase = valorBase;
        this.descricao = descricao;
    }

    @Override
    public double calcular() {
        return valorBase;
    }

    @Override
    public String getDescricao() {
        return descricao + ": R$ " + String.format("%.2f", valorBase);
    }
}

