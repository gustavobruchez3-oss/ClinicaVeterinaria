package patterns.strategy;

public class DescontoConvenio implements DescontoStrategy {
    @Override public double aplicar(double valor) { return valor * 0.80; }
    @Override public String getNome() { return "convênio -20%"; }
}
