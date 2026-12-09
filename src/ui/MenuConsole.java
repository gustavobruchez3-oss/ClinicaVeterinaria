package ui;

import model.*;
import patterns.singleton.RepositorioClinica;
import patterns.strategy.*;
import service.AgendamentoService;
import service.CadastroService;
import util.JsonUtil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class MenuConsole {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final Scanner in = new Scanner(System.in);
    private final RepositorioClinica repo = RepositorioClinica.getInstancia();
    private final CadastroService cadastro = new CadastroService();
    private final AgendamentoService agendamento = new AgendamentoService();

    public void iniciar() {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInt("Escolha: ");
            try {
                executar(opcao);
            } catch (RuntimeException e) {
                System.out.println("\n[Erro] " + e.getMessage());
            }
        } while (opcao != 0);
        System.out.println("Até logo!");
    }

    private void exibirMenu() {
        System.out.println("\n=== CLÍNICA VETERINÁRIA ===");
        System.out.println("1. Cadastrar tutor");
        System.out.println("2. Cadastrar animal (para um tutor)");
        System.out.println("3. Cadastrar funcionário (veterinário/atendente)");
        System.out.println("4. Listar tutores e animais");
        System.out.println("5. Buscar animal por nome");
        System.out.println("6. Agendar consulta");
        System.out.println("7. Listar consultas e valores");
        System.out.println("8. Folha de pagamento (polimorfismo)");
        System.out.println("9. Exportar dados para JSON (Gson)");
        System.out.println("10. Carregar dados de exemplo");
        System.out.println("0. Sair");
    }

    private void executar(int opcao) {
        switch (opcao) {
            case 1 -> cadastrarTutor();
            case 2 -> cadastrarAnimal();
            case 3 -> cadastrarFuncionario();
            case 4 -> listarTutores();
            case 5 -> buscarAnimal();
            case 6 -> agendarConsulta();
            case 7 -> listarConsultas();
            case 8 -> folhaDePagamento();
            case 9 -> exportar();
            case 10 -> { cadastro.carregarDadosExemplo(); System.out.println("Dados de exemplo carregados."); }
            case 0 -> { }
            default -> System.out.println("Opção inválida.");
        }
    }

    // ---------- cadastros ----------
    private void cadastrarTutor() {
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        String tel = lerTexto("Telefone: ");
        cadastro.cadastrarTutor(nome, cpf, tel);
        System.out.println("Tutor cadastrado!");
    }

    private void cadastrarAnimal() {
        Tutor t = escolherTutor();
        if (t == null) return;
        String nome = lerTexto("Nome do animal: ");
        String especie = lerTexto("Espécie: ");
        String raca = lerTexto("Raça: ");
        double peso = lerDouble("Peso (kg): ");
        cadastro.cadastrarAnimal(t, nome, especie, raca, peso);
        System.out.println("Animal cadastrado!");
    }

    private void cadastrarFuncionario() {
        int tipo = lerInt("1 = Veterinário, 2 = Atendente: ");
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        double salario = lerDouble("Salário base: ");
        if (tipo == 1) {
            cadastro.cadastrarVeterinario(nome, cpf, salario, lerTexto("CRMV: "));
        } else if (tipo == 2) {
            cadastro.cadastrarAtendente(nome, cpf, salario, lerInt("Horas extras: "));
        } else {
            System.out.println("Tipo inválido.");
            return;
        }
        System.out.println("Funcionário cadastrado!");
    }

    // ---------- listagem e busca ----------
    private void listarTutores() {
        if (repo.getTutores().isEmpty()) { System.out.println("Nenhum tutor cadastrado."); return; }
        for (Tutor t : repo.getTutores()) {
            System.out.println(t);
            for (Animal a : t.getAnimais()) System.out.println("    - " + a);
        }
    }

    private void buscarAnimal() {
        List<Animal> achados = repo.buscarAnimaisPorNome(lerTexto("Nome (ou parte): "));
        if (achados.isEmpty()) System.out.println("Nenhum animal encontrado.");
        for (Animal a : achados) {
            System.out.println(a);
            for (String r : a.getProntuario().getRegistros()) System.out.println("    prontuário: " + r);
        }
    }

    // ---------- operação de negócio ----------
    private void agendarConsulta() {
        Tutor tutor = escolherTutor();
        if (tutor == null) return;
        if (tutor.getAnimais().isEmpty()) { System.out.println("Esse tutor não tem animais."); return; }

        System.out.println("Animais:");
        for (int i = 0; i < tutor.getAnimais().size(); i++)
            System.out.println((i + 1) + ". " + tutor.getAnimais().get(i));
        Animal animal = tutor.getAnimais().get(lerIndice("Animal: ", tutor.getAnimais().size()));

        List<Veterinario> vets = repo.getVeterinarios();
        if (vets.isEmpty()) { System.out.println("Cadastre um veterinário primeiro."); return; }
        System.out.println("Veterinários:");
        for (int i = 0; i < vets.size(); i++) System.out.println((i + 1) + ". " + vets.get(i));
        Veterinario vet = vets.get(lerIndice("Veterinário: ", vets.size()));

        String data = lerTexto("Data/hora (dd/MM/aaaa HH:mm) ou ENTER para próximo horário livre: ");
        Consulta c;
        if (data.isBlank()) {
            c = agendamento.agendar(animal, vet);
        } else {
            try {
                c = agendamento.agendar(animal, vet, LocalDateTime.parse(data, FMT));
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Formato de data inválido.");
            }
        }

        System.out.println("Desconto: 1 = nenhum, 2 = convênio, 3 = tutor fiel");
        switch (lerInt("Escolha: ")) {
            case 2 -> c.setDesconto(new DescontoConvenio());
            case 3 -> c.setDesconto(new DescontoTutorFiel(tutor));
            default -> c.setDesconto(new DescontoNenhum());
        }
        System.out.println("Consulta agendada: " + c);
    }

    private void listarConsultas() {
        if (repo.getConsultas().isEmpty()) { System.out.println("Nenhuma consulta agendada."); return; }
        double total = 0;
        for (Consulta c : repo.getConsultas()) {
            System.out.println(c);
            total += c.calcularValor();
        }
        System.out.printf("Total a faturar: R$ %.2f%n", total);
    }

    private void folhaDePagamento() {
        if (repo.getFuncionarios().isEmpty()) { System.out.println("Nenhum funcionário cadastrado."); return; }
        for (Funcionario f : repo.getFuncionarios()) // POLIMORFISMO
            System.out.printf("%-35s R$ %.2f%n", f.getCargo() + " - " + f.getNome(), f.calcularSalario());
    }

    private void exportar() {
        try {
            JsonUtil.exportar(repo, "clinica.json");
            System.out.println("Dados exportados para clinica.json");
        } catch (java.io.IOException e) {
            throw new RuntimeException("Falha ao gravar o arquivo: " + e.getMessage());
        }
    }

    // ---------- utilitários de leitura ----------
    private Tutor escolherTutor() {
        Tutor t = repo.buscarTutorPorCpf(lerTexto("CPF do tutor: "));
        if (t == null) System.out.println("Tutor não encontrado.");
        return t;
    }

    private String lerTexto(String msg) {
        System.out.print(msg);
        return in.nextLine().trim();
    }

    private int lerInt(String msg) {
        while (true) {
            try { return Integer.parseInt(lerTexto(msg)); }
            catch (NumberFormatException e) { System.out.println("Digite um número inteiro."); }
        }
    }

    private double lerDouble(String msg) {
        while (true) {
            try { return Double.parseDouble(lerTexto(msg).replace(',', '.')); }
            catch (NumberFormatException e) { System.out.println("Digite um número válido."); }
        }
    }

    private int lerIndice(String msg, int tamanho) {
        while (true) {
            int n = lerInt(msg);
            if (n >= 1 && n <= tamanho) return n - 1;
            System.out.println("Escolha entre 1 e " + tamanho + ".");
        }
    }
}
