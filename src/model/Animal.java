package model;

public class Animal {
    private String nome;
    private String especie;
    private String raca;
    private double peso;
    private final Prontuario prontuario; // COMPOSIÇÃO: criado junto com o animal

    public Animal(String nome, String especie) {
        this(nome, especie, "SRD", 1.0);
    }

    public Animal(String nome, String especie, String raca, double peso) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        setPeso(peso);
        this.prontuario = new Prontuario();
    }

    public String getNome() { return nome; }
    public String getEspecie() { return especie; }
    public String getRaca() { return raca; }
    public double getPeso() { return peso; }
    public Prontuario getProntuario() { return prontuario; }

    public void setPeso(double peso) {
        if (peso <= 0) throw new IllegalArgumentException("Peso deve ser maior que zero.");
        this.peso = peso;
    }

    @Override
    public String toString() {
        return nome + " [" + especie + ", " + raca + ", " + peso + " kg]";
    }
}
