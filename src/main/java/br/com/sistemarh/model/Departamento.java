package br.com.sistemarh.model;

/**
 * Entidade de domínio que representa os departamentos da empresa.
 * Responsável por agrupar cargos e organizar os centros de custo para relatórios.
 */
public class Departamento {

    private Integer id;
    private String nome;
    private String sigla;
    private String centroDeCusto;

    public Departamento() {}

    public Departamento(Integer id, String nome, String sigla, String centroDeCusto) {
        this.id = id;
        this.nome = nome;
        this.sigla = sigla;
        this.centroDeCusto = centroDeCusto;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) {this.nome = nome  ; }

    public String getSigla() { return sigla; }
    public void setSigla(String sigla) { this.sigla = sigla; }

    public String getCentroDeCusto() { return centroDeCusto; }
    public void setCentroDeCusto(String centroDeCusto) { this.centroDeCusto = centroDeCusto; }
}
