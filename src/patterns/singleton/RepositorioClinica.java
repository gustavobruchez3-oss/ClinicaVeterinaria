package patterns.singleton;

import model.Animal;
import model.Consulta;
import model.Funcionario;
import model.Tutor;
import model.Veterinario;

import java.util.ArrayList;
import java.util.List;

/** PADRÃO SINGLETON: uma única base de dados em memória para todo o sistema. */
public class RepositorioClinica {
    private static RepositorioClinica instancia;

    private final List<Tutor> tutores = new ArrayList<>();
    private final List<Funcionario> funcionarios = new ArrayList<>();
    private final List<Consulta> consultas = new ArrayList<>();

    private RepositorioClinica() { }

    public static synchronized RepositorioClinica getInstancia() {
        if (instancia == null) instancia = new RepositorioClinica();
        return instancia;
    }

    public List<Tutor> getTutores() { return tutores; }
    public List<Funcionario> getFuncionarios() { return funcionarios; }
    public List<Consulta> getConsultas() { return consultas; }

    public Tutor buscarTutorPorCpf(String cpf) {
        for (Tutor t : tutores) if (t.getCpf().equals(cpf)) return t;
        return null;
    }

    public List<Animal> buscarAnimaisPorNome(String trecho) {
        List<Animal> achados = new ArrayList<>();
        for (Tutor t : tutores)
            for (Animal a : t.getAnimais())
                if (a.getNome().toLowerCase().contains(trecho.toLowerCase())) achados.add(a);
        return achados;
    }

    public List<Veterinario> getVeterinarios() {
        List<Veterinario> vets = new ArrayList<>();
        for (Funcionario f : funcionarios) if (f instanceof Veterinario v) vets.add(v);
        return vets;
    }
}
