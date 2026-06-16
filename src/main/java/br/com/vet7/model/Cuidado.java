package br.com.vet7.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Cuidado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tipo;
    private LocalDate dataPrevista;
    private LocalTime horaPrevista;
    private LocalDate dataRealizada;
    private String responsavel;
    private String localAtendimento;
    private String estimativaChegada;
    private String statusConfirmacao = "Aguardando confirmação da equipe responsável";
    private String observacao;
    private boolean concluido = false;

    @ManyToOne
    private Animal animal;

    public Cuidado() {
    }

    public Long getId() { return id; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public LocalDate getDataPrevista() { return dataPrevista; }
    public void setDataPrevista(LocalDate dataPrevista) { this.dataPrevista = dataPrevista; }

    public LocalTime getHoraPrevista() { return horaPrevista; }
    public void setHoraPrevista(LocalTime horaPrevista) { this.horaPrevista = horaPrevista; }

    public LocalDate getDataRealizada() { return dataRealizada; }
    public void setDataRealizada(LocalDate dataRealizada) { this.dataRealizada = dataRealizada; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }

    public String getLocalAtendimento() { return localAtendimento; }
    public void setLocalAtendimento(String localAtendimento) { this.localAtendimento = localAtendimento; }

    public String getEstimativaChegada() { return estimativaChegada; }
    public void setEstimativaChegada(String estimativaChegada) { this.estimativaChegada = estimativaChegada; }

    public String getStatusConfirmacao() { return statusConfirmacao; }
    public void setStatusConfirmacao(String statusConfirmacao) { this.statusConfirmacao = statusConfirmacao; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public boolean isConcluido() { return concluido; }
    public void setConcluido(boolean concluido) { this.concluido = concluido; }

    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }
}
