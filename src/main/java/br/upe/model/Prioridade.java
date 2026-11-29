package br.upe.model;

public enum Prioridade {
    URGENTE("Urgente"),
    ATENCAO("Atenção"),
    TRANQUILO("Tranquilo");

    private final String descricao;

    Prioridade(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
