package model;

/** Nível 3 da hierarquia. */
public class Atendente extends Funcionario {
    private int horasExtras;

    public Atendente(String nome, String cpf, double salarioBase) {
        this(nome, cpf, salarioBase, 0);
    }

    public Atendente(String nome, String cpf, double salarioBase, int horasExtras) {
        super(nome, cpf, salarioBase);
        this.horasExtras = horasExtras;
    }

    public void setHorasExtras(int horasExtras) { this.horasExtras = horasExtras; }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + horasExtras * 20.0;
    }

    @Override
    public String getCargo() { return "Atendente"; }
}
