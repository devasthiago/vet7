package br.com.vet7.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
public class Atendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private String prioridade;
    private LocalDate dataDesejada;
    private LocalTime horaDesejada;
    private String localIncidente;
    private String estimativaChegada;
    private String sinaisClinicos;
    private String profissional;
    private String status = "Solicitado";
    private LocalDateTime criadoEm = LocalDateTime.now();

    @ManyToOne
    private Animal animal;

    public Long getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public LocalDate getDataDesejada() {
        return dataDesejada;
    }

    public void setDataDesejada(LocalDate dataDesejada) {
        this.dataDesejada = dataDesejada;
    }

    public LocalTime getHoraDesejada() {
        return horaDesejada;
    }

    public void setHoraDesejada(LocalTime horaDesejada) {
        this.horaDesejada = horaDesejada;
    }

    public String getLocalIncidente() {
        return localIncidente;
    }

    public void setLocalIncidente(String localIncidente) {
        this.localIncidente = localIncidente;
    }

    public String getEstimativaChegada() {
        return estimativaChegada;
    }

    public void setEstimativaChegada(String estimativaChegada) {
        this.estimativaChegada = estimativaChegada;
    }

    public String getSinaisClinicos() {
        return sinaisClinicos;
    }

    public void setSinaisClinicos(String sinaisClinicos) {
        this.sinaisClinicos = sinaisClinicos;
    }

    public String getProfissional() {
        return profissional;
    }

    public void setProfissional(String profissional) {
        this.profissional = profissional;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }
}
