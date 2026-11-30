package br.upe.controller;

import br.upe.model.Tarefa;
import br.upe.model.TarefaTableModel;

public class TarefaControlador {

    private TarefaTableModel tarefaTableModel;

    public TarefaControlador() {
        tarefaTableModel = new TarefaTableModel();
    }

    public void adicionarTarefaAtiva(Tarefa tarefa) {
        tarefaTableModel.adicionarTarefa(tarefa);
    }

    public void exibirFinalizadas(boolean exibir) {
        tarefaTableModel.setExibirFinalizadas(exibir);
    }

    public void removerTarefa(int linha) {
        tarefaTableModel.removerTarefa(linha);
    }

    public void definirTempoEstimado(int linha, String tempo) {
        tarefaTableModel.definirTempoEstimado(linha, tempo);
    }

    public TarefaTableModel getTarefaTableModel() {
        return tarefaTableModel;
    }
}