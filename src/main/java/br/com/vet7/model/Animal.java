package br.com.vet7.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.time.LocalDate;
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
    private String pai;
    private String mae;
    private String avoMaterno;
    private String registro;
    private String sexo;
    private String pelagem;
    private String grauSangue;
    private LocalDate nascimento;
    private String propriedade;
    private String cidade;
    private String cep;
    private String proprietario;
    private String foto;
    private String video;
    private Double valorServico;
    private String tipoServico;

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

    public String getPai() {
        return pai;
    }

    public void setPai(String pai) {
        this.pai = pai;
    }

    public String getMae() {
        return mae;
    }

    public void setMae(String mae) {
        this.mae = mae;
    }

    public String getAvoMaterno() {
        return avoMaterno;
    }

    public void setAvoMaterno(String avoMaterno) {
        this.avoMaterno = avoMaterno;
    }

    public String getRegistro() {
        return registro;
    }

    public void setRegistro(String registro) {
        this.registro = registro;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getPelagem() {
        return pelagem;
    }

    public void setPelagem(String pelagem) {
        this.pelagem = pelagem;
    }

    public String getGrauSangue() {
        return grauSangue;
    }

    public void setGrauSangue(String grauSangue) {
        this.grauSangue = grauSangue;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public void setNascimento(LocalDate nascimento) {
        this.nascimento = nascimento;
    }

    public String getPropriedade() {
        return propriedade;
    }

    public void setPropriedade(String propriedade) {
        this.propriedade = propriedade;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getProprietario() {
        return proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String video) {
        this.video = video;
    }

    public Double getValorServico() {
        return valorServico;
    }

    public void setValorServico(Double valorServico) {
        this.valorServico = valorServico;
    }

    public String getTipoServico() {
        return tipoServico;
    }

    public void setTipoServico(String tipoServico) {
        this.tipoServico = tipoServico;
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

        for (Intercorrencia intercorrencia : intercorrencias) {
            if ("Urgência".equals(intercorrencia.getGravidade())) {
                return "Emergência";
            }

            if ("Grave".equals(intercorrencia.getGravidade())) {
                return "Atenção";
            }
        }

        return "Em observação";
    }
}
