package br.upe.model;

import java.time.LocalDate;

public class Tarefa {

    private String descricao;
    private LocalDate dataVencimento;
    private Prioridade prioridade;
    private String tempoEstimado;
    private Boolean finalizada;

    public Tarefa(String descricao) {
        this.descricao = descricao;
        this.finalizada = false;
        this.prioridade = Prioridade.TRANQUILO;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public void setDataVencimento(LocalDate dataVencimento) {
        this.dataVencimento = dataVencimento;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public String getTempoEstimado() {
        return tempoEstimado;
    }

    public void setTempoEstimado(String tempoEstimado) {
        this.tempoEstimado = tempoEstimado;
    }

    public Boolean isFinalizada() {
        return finalizada;
    }

    public void setFinalizada(Boolean finalizada) {
        this.finalizada = finalizada;
    }
}