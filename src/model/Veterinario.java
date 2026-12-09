package model;

/** Nível 3 da hierarquia. */
public class Veterinario extends Funcionario {
    private final String crmv;
    private int consultasNoMes;

    public Veterinario(String nome, String cpf, double salarioBase, String crmv) {
        super(nome, cpf, salarioBase);
        this.crmv = crmv;
    }

    public String getCrmv() { return crmv; }
    public int getConsultasNoMes() { return consultasNoMes; }
    public void registrarConsulta() { consultasNoMes++; }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + consultasNoMes * 30.0; // comissão por consulta
    }

    @Override
    public String getCargo() { return "Veterinário(a) CRMV " + crmv; }
}
