# Relatório — Sistema de Gestão de Clínica Veterinária

**Disciplina:** ____________  **Professor:** ____________
**Integrantes:** Mateus, Emerson e Gustavo
**Repositório:** <URL>

## 1. Introdução
(Descreva em 1 parágrafo o objetivo do sistema: cadastrar tutores, animais e funcionários,
agendar consultas com cobrança e desconto, e gerar folha de pagamento.)

## 2. Diagrama de classes
(Insira aqui o UML — draw.io ou PlantUML. Ver `diagrama.puml` na raiz do projeto.)

## 3. Tabela conceito -> classe/arquivo -> justificativa
| Conceito | Classe / arquivo | Justificativa |
|---|---|---|
| Mínimo de 8 classes | 9 classes em `src/model/` + services, strategies, etc. | Pessoa, Funcionario, Veterinario, Atendente, Tutor, Endereco, Animal, Prontuario, Consulta |
| Atributos privados e encapsulamento | Todas as classes de `src/model/` | Acesso só por getters/setters; `setPeso` valida peso > 0, `setNome` valida nome |
| Construtores sobrecarregados | `Animal`, `Tutor`, `Pessoa`, `Atendente`, `Consulta` | Ex.: `Animal(nome, especie)` e `Animal(nome, especie, raca, peso)` |
| Associação | `Consulta` -> `Animal` e `Veterinario` | A consulta apenas usa os objetos, que existem sem ela |
| Agregação | `Tutor` possui `List<Animal>` | O animal é cadastrado separadamente e pode mudar de tutor |
| Composição | `Animal` ◆ `Prontuario`; `Pessoa` ◆ `Endereco` | Criados dentro do construtor do dono; não existem sem ele |
| Herança de 3 níveis | `Pessoa` -> `Funcionario` -> `Veterinario` / `Atendente` | Reuso de nome/CPF/salário base |
| Polimorfismo | `MenuConsole.folhaDePagamento()` | `for (Funcionario f : lista) f.calcularSalario()` executa a versão de cada subclasse |
| Classe abstrata + método abstrato | `Funcionario` (`calcularSalario`, `getCargo`) e `Pessoa` | Cada cargo define o próprio cálculo |
| Interface | `Cobravel`, `DescontoStrategy` | Contratos implementados por `Consulta` e pelas regras de desconto |
| Sobrescrita | `calcularSalario()`, `getCargo()`, `toString()` | Subclasses redefinem o comportamento herdado |
| Sobrecarga de métodos | `AgendamentoService.agendar(...)` | Versão com data/hora e versão que busca o próximo horário livre |
| Pacotes | `model`, `interfaces`, `patterns`, `service`, `util`, `ui` | Separação de responsabilidades |
| Biblioteca | Gson em `util/JsonUtil` (jar na pasta `lib/`) | Exporta os dados da clínica para `clinica.json` |
| Padrão Singleton | `patterns/singleton/RepositorioClinica` | Uma única base de dados compartilhada pelos services e pelo menu |
| Padrão Strategy | `patterns/strategy/*` e `Consulta.setDesconto` | Regra de desconto trocada em tempo de execução |
| Menu: cadastro | Opções 1, 2, 3 | Tutor, animal, funcionário |
| Menu: listagem | Opções 4, 7, 8 | Tutores/animais, consultas, folha |
| Menu: busca | Opção 5 | Busca animal por trecho do nome |
| Operação de negócio | Opção 6 (`AgendamentoService`) | Agendamento com checagem de conflito e cálculo de valor com desconto |

## 4. Padrões de projeto
**Singleton:** (por que escolhemos; o que ele evita — várias bases de dados diferentes.)
**Strategy:** (por que escolhemos; como novos descontos entram sem alterar `Consulta`.)

## 5. Execução
(Insira 3 a 4 prints do menu funcionando.)

## 6. Divisão do trabalho e conclusão
- Mateus: pessoas e herança
- Emerson: animais, consultas e Strategy
- Gustavo: Singleton, services, Gson e menu
