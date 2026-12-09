package patterns.strategy;

/** PADRÃO STRATEGY: cada implementação é uma regra de desconto intercambiável. */
public interface DescontoStrategy {
    double aplicar(double valor);
    String getNome();
}
