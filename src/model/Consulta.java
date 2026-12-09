package model;

import interfaces.Cobravel;
import patterns.strategy.DescontoNenhum;
import patterns.strategy.DescontoStrategy;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Consulta implements Cobravel {
    public static final double VALOR_PADRAO = 120.0;
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // ASSOCIAÇÃO: a consulta usa Animal e Veterinario, mas não é "dona" deles
    private final Animal animal;
    private final Veterinario veterinario;
    private final LocalDateTime dataHora;
    private final double valorBase;
    private transient DescontoStrategy desconto = new DescontoNenhum();

    public Consulta(Animal animal, Veterinario veterinario, LocalDateTime dataHora) {
        this(animal, veterinario, dataHora, VALOR_PADRAO);
    }

    public Consulta(Animal animal, Veterinario veterinario, LocalDateTime dataHora, double valorBase) {
        this.animal = animal;
        this.veterinario = veterinario;
        this.dataHora = dataHora;
        this.valorBase = valorBase;
    }

    public Animal getAnimal() { return animal; }
    public Veterinario getVeterinario() { return veterinario; }
    public LocalDateTime getDataHora() { return dataHora; }

    /** Troca a estratégia de desconto em tempo de execução (padrão Strategy). */
    public void setDesconto(DescontoStrategy desconto) { this.desconto = desconto; }

    @Override
    public double calcularValor() { return desconto.aplicar(valorBase); }

    @Override
    public String toString() {
        return String.format("%s | %s com %s | R$ %.2f (%s)", dataHora.format(FMT), animal.getNome(),
                veterinario.getNome(), calcularValor(), desconto.getNome());
    }
}
