package model;

/** Nível 1 da hierarquia: Pessoa -> Funcionario -> Veterinario/Atendente. */
public abstract class Pessoa {
    private String nome;
    private String cpf;
    private final Endereco endereco; // COMPOSIÇÃO: o endereço nasce e morre com a pessoa

    public Pessoa(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = new Endereco();
    }

    public Pessoa(String nome, String cpf, String rua, String cidade) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = new Endereco(rua, cidade);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido.");
        this.nome = nome;
    }
    public String getCpf() { return cpf; }
    public Endereco getEndereco() { return endereco; }

    @Override
    public String toString() { return nome + " (CPF: " + cpf + ")"; }
}
