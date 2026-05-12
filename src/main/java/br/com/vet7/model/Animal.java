package br.com.vet7.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String raca;

    private Integer idade;

    private Double peso;

    private String finalidade;

    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL)
    private List<Intercorrencia> intercorrencias;

    @OneToMany(mappedBy = "animal", cascade = CascadeType.ALL)
    private List<Cuidado> cuidados;

    public Animal() {
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public String getFinalidade() {
        return finalidade;
    }

    public void setFinalidade(String finalidade) {
        this.finalidade = finalidade;
    }

    public List<Intercorrencia> getIntercorrencias() {
        return intercorrencias;
    }

    public void setIntercorrencias(List<Intercorrencia> intercorrencias) {
        this.intercorrencias = intercorrencias;
    }
    public List<Cuidado> getCuidados() {
    return cuidados;
    }

    public void setCuidados(List<Cuidado> cuidados) {
    this.cuidados = cuidados;
    }
    public String getStatus() {

    if (intercorrencias == null || intercorrencias.isEmpty()) {
        return "Saudável";
    }

    for (Intercorrencia i : intercorrencias) {

        if ("Urgência".equals(i.getGravidade())) {
            return "Emergência";
        }

        if ("Grave".equals(i.getGravidade())) {
            return "Atenção";
        }
    }

    return "Em observação";
}
}