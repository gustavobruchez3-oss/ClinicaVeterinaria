package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tutor extends Pessoa {
    private String telefone;
    // AGREGAÇÃO: os animais existem independentemente do tutor (podem trocar de tutor)
    private final List<Animal> animais = new ArrayList<>();

    public Tutor(String nome, String cpf) {
        this(nome, cpf, "Não informado");
    }

    public Tutor(String nome, String cpf, String telefone) {
        super(nome, cpf);
        this.telefone = telefone;
    }

    public String getTelefone() { return telefone; }
    public void adicionarAnimal(Animal a) { animais.add(a); }
    public void removerAnimal(Animal a) { animais.remove(a); }
    public List<Animal> getAnimais() { return Collections.unmodifiableList(animais); }

    @Override
    public String toString() {
        return "Tutor: " + super.toString() + " | Tel: " + telefone + " | Animais: " + animais.size();
    }
}
