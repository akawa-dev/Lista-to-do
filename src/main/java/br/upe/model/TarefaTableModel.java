package br.upe.model;

import javax.swing.table.AbstractTableModel;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TarefaTableModel extends AbstractTableModel {

    public static final int COLUNA_FINALIZADA = 0;
    public static final int COLUNA_DESCRICAO = 1;
    public static final int COLUNA_VENCIMENTO = 2;
    public static final int COLUNA_PRIORIDADE = 3;
    public static final int COLUNA_TEMPO = 4;
    public static final int COLUNA_LIXEIRA = 5;

    private static final String[] NOMES_COLUNAS = {"", "Descrição", "Vencimento", "Prioridade", "Tempo", ""};

    public static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private List<Tarefa> tarefasAtivas;
    private List<Tarefa> tarefasFinalizadas;
    private boolean exibirFinalizadas;

    public static LocalDate converterData(String texto) {
        if (texto == null || texto.replaceAll("[_/ ]", "").isEmpty()) {
            return null;
        }
        return LocalDate.parse(texto.trim(), FORMATO_DATA);
    }

    public TarefaTableModel() {
        tarefasAtivas = new ArrayList<>();
        tarefasFinalizadas = new ArrayList<>();
    }

    @Override
    public int getRowCount() {
        return tarefasAtivas.size();
    }

    @Override
    public int getColumnCount() {
        return NOMES_COLUNAS.length;
    }

    @Override
    public String getColumnName(int coluna) {
        return NOMES_COLUNAS[coluna];
    }

    @Override
    public Class<?> getColumnClass(int coluna) {
        switch (coluna) {
            case COLUNA_FINALIZADA:
                return Boolean.class;
            case COLUNA_PRIORIDADE:
                return Prioridade.class;
            default:
                return String.class;
        }
    }

    @Override
    public Object getValueAt(int linha, int coluna) {
        Tarefa tarefa = tarefasAtivas.get(linha);
        switch (coluna) {
            case COLUNA_FINALIZADA:
                return tarefa.isFinalizada();
            case COLUNA_DESCRICAO:
                return tarefa.getDescricao();
            case COLUNA_VENCIMENTO:
                if (tarefa.getDataVencimento() == null) {
                    return "";
                }
                return tarefa.getDataVencimento().format(FORMATO_DATA);
            case COLUNA_PRIORIDADE:
                return tarefa.getPrioridade();
            case COLUNA_TEMPO:
                if (tarefa.getTempoEstimado() == null) {
                    return "Definir tempo";
                }
                return tarefa.getTempoEstimado();
            default:
                return null;
        }
    }

    @Override
    public boolean isCellEditable(int linha, int coluna) {
        return coluna == COLUNA_FINALIZADA
                || coluna == COLUNA_DESCRICAO
                || coluna == COLUNA_VENCIMENTO
                || coluna == COLUNA_PRIORIDADE;
    }

    @Override
    public void setValueAt(Object valor, int linha, int coluna) {
        Tarefa tarefa = tarefasAtivas.get(linha);
        switch (coluna) {
            case COLUNA_FINALIZADA:
                marcarFinalizada(tarefa, (Boolean) valor);
                break;
            case COLUNA_DESCRICAO:
                String novoTexto = valor.toString().trim();
                if (!novoTexto.isEmpty()) {
                    tarefa.setDescricao(novoTexto);
                    fireTableCellUpdated(linha, coluna);
                }
                break;
            case COLUNA_VENCIMENTO:
                tarefa.setDataVencimento(converterData(valor.toString()));
                ordenar();
                break;
            case COLUNA_PRIORIDADE:
                tarefa.setPrioridade((Prioridade) valor);
                ordenar();
                break;
        }
    }

    private void marcarFinalizada(Tarefa tarefa, boolean finalizada) {
        tarefa.setFinalizada(finalizada);
        if (finalizada) {
            tarefasFinalizadas.add(tarefa);
            if (!exibirFinalizadas) {
                tarefasAtivas.remove(tarefa);
            }
        } else {
            tarefasFinalizadas.remove(tarefa);
        }
        fireTableDataChanged();
    }

    public void adicionarTarefa(Tarefa tarefa) {
        tarefasAtivas.add(tarefa);
        ordenar();
    }

    public void removerTarefa(int linha) {
        Tarefa tarefa = tarefasAtivas.remove(linha);
        tarefasFinalizadas.remove(tarefa);
        fireTableRowsDeleted(linha, linha);
    }

    public void definirTempoEstimado(int linha, String tempo) {
        tarefasAtivas.get(linha).setTempoEstimado(tempo);
        fireTableCellUpdated(linha, COLUNA_TEMPO);
    }

    public void setExibirFinalizadas(boolean exibir) {
        exibirFinalizadas = exibir;
        if (exibir) {
            tarefasAtivas.addAll(tarefasFinalizadas);
        } else {
            tarefasAtivas.removeAll(tarefasFinalizadas);
        }
        ordenar();
    }

    private void ordenar() {
        tarefasAtivas.sort(Comparator.comparing(Tarefa::getPrioridade)
                .thenComparing(Tarefa::getDataVencimento, Comparator.nullsLast(Comparator.naturalOrder())));
        fireTableDataChanged();
    }
}