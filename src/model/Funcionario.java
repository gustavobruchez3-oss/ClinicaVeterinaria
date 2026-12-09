package model;

/** Nível 2 da hierarquia. Classe abstrata com métodos abstratos. */
public abstract class Funcionario extends Pessoa {
    private final double salarioBase;

    public Funcionario(String nome, String cpf, double salarioBase) {
        super(nome, cpf);
        this.salarioBase = salarioBase;
    }

    protected double getSalarioBase() { return salarioBase; }

    public abstract double calcularSalario();
    public abstract String getCargo();

    @Override
    public String toString() { return getCargo() + ": " + super.toString(); }
}
