package br.com.sistemarh.model;

/**
 * Entidade de domínio que representa o cargo (papel) de um funcionário na empresa.
 * Todo cargo está fortemente associado a um Departamento.
 */
public class Cargo {

    private Integer id;
    private String nome;

    // Dica de manutenção: No futuro, podemos refatorar 'nivel' para um Enum (JUNIOR, PLENO, SENIOR)
    // Isso evitaria que usuários digitassem valores inválidos no ConsoleView.
    private String nivel;

    // Atributo crucial: O salário base será usado pelo FolhaPagamentoService
    // para calcular o salário bruto de acordo com o tipo de contrato (CLT ou PJ).
    private Double salarioBase;

    // Relacionamento (Associação): Define a qual setor este cargo pertence.
    private Departamento departamento;

    /**
     * Construtor vazio.
     * Obrigatório para flexibilidade e futuras integrações com frameworks de banco de dados.
     */
    public Cargo() {}

    public Cargo(Integer id, String nome, String nivel, Double salarioBase, Departamento departamento) {
        this.id = id;
        this.nome = nome;
        this.nivel = nivel;
        this.salarioBase = salarioBase;
        this.departamento = departamento;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public Double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(Double salarioBase) { this.salarioBase = salarioBase; }

    public Departamento getDepartamento() { return departamento; }
    public void setDepartamento(Departamento departamento) { this.departamento = departamento; }
}