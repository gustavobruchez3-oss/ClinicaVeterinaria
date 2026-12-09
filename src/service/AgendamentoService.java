package service;

import model.Animal;
import model.Consulta;
import model.Veterinario;
import patterns.singleton.RepositorioClinica;

import java.time.LocalDateTime;

public class AgendamentoService {
    private final RepositorioClinica repo = RepositorioClinica.getInstancia();

    /** Agenda em data/hora escolhida. */
    public Consulta agendar(Animal animal, Veterinario vet, LocalDateTime dataHora) {
        if (dataHora.isBefore(LocalDateTime.now()))
            throw new IllegalArgumentException("Não é possível agendar no passado.");
        if (temConflito(vet, dataHora))
            throw new IllegalStateException("O veterinário já tem consulta nesse horário.");
        Consulta c = new Consulta(animal, vet, dataHora);
        repo.getConsultas().add(c);
        vet.registrarConsulta();
        animal.getProntuario().adicionarRegistro("Consulta agendada com " + vet.getNome() + " em " + dataHora);
        return c;
    }

    /** SOBRECARGA: agenda no próximo horário livre do veterinário (08h às 17h, de hora em hora). */
    public Consulta agendar(Animal animal, Veterinario vet) {
        LocalDateTime candidato = LocalDateTime.now().plusHours(1).withMinute(0).withSecond(0).withNano(0);
        while (true) {
            if (candidato.getHour() < 8) candidato = candidato.withHour(8);
            else if (candidato.getHour() >= 18) candidato = candidato.plusDays(1).withHour(8);
            if (!temConflito(vet, candidato)) return agendar(animal, vet, candidato);
            candidato = candidato.plusHours(1);
        }
    }

    private boolean temConflito(Veterinario vet, LocalDateTime dataHora) {
        for (Consulta c : repo.getConsultas())
            if (c.getVeterinario() == vet && c.getDataHora().equals(dataHora)) return true;
        return false;
    }
}
