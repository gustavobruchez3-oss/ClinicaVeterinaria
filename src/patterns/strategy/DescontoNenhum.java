package patterns.strategy;

public class DescontoNenhum implements DescontoStrategy {
    @Override public double aplicar(double valor) { return valor; }
    @Override public String getNome() { return "sem desconto"; }
}
