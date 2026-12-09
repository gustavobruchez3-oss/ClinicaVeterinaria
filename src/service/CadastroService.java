package service;

import model.*;
import patterns.singleton.RepositorioClinica;

public class CadastroService {
    private final RepositorioClinica repo = RepositorioClinica.getInstancia();

    public Tutor cadastrarTutor(String nome, String cpf, String telefone) {
        if (repo.buscarTutorPorCpf(cpf) != null)
            throw new IllegalStateException("Já existe tutor com esse CPF.");
        Tutor t = new Tutor(nome, cpf, telefone);
        repo.getTutores().add(t);
        return t;
    }

    public Animal cadastrarAnimal(Tutor tutor, String nome, String especie, String raca, double peso) {
        Animal a = new Animal(nome, especie, raca, peso);
        tutor.adicionarAnimal(a);
        return a;
    }

    public Veterinario cadastrarVeterinario(String nome, String cpf, double salario, String crmv) {
        Veterinario v = new Veterinario(nome, cpf, salario, crmv);
        repo.getFuncionarios().add(v);
        return v;
    }

    public Atendente cadastrarAtendente(String nome, String cpf, double salario, int horasExtras) {
        Atendente a = new Atendente(nome, cpf, salario, horasExtras);
        repo.getFuncionarios().add(a);
        return a;
    }

    public void carregarDadosExemplo() {
        if (!repo.getTutores().isEmpty()) return;
        Tutor ana = cadastrarTutor("Ana Souza", "111.111.111-11", "(49) 99999-0001");
        cadastrarAnimal(ana, "Rex", "Cachorro", "Labrador", 28.5);
        cadastrarAnimal(ana, "Mimi", "Gato", "Siamês", 4.2);
        Tutor bruno = cadastrarTutor("Bruno Lima", "222.222.222-22", "(49) 99999-0002");
        cadastrarAnimal(bruno, "Thor", "Cachorro", "Pug", 8.0);
        cadastrarVeterinario("Dra. Carla Mendes", "333.333.333-33", 5000, "SC-1234");
        cadastrarVeterinario("Dr. Paulo Rocha", "444.444.444-44", 5000, "SC-5678");
        cadastrarAtendente("Joana Reis", "555.555.555-55", 2200, 10);
    }
}
