package br.upe.ui;

import br.upe.controller.TarefaControlador;
import br.upe.model.Prioridade;
import br.upe.model.Tarefa;
import br.upe.model.TarefaTableModel;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.MaskFormatter;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class TelaPrincipal {

    private static final String[] OPCOES_TEMPO = {"Menos de 10 min", "15 min", "30 min", "1 hora", "2 horas"};

    private JPanel pnlMain;
    private JTextField txtDescricaoTarefa;
    private JFormattedTextField txtDataVencimento;
    private JComboBox<Prioridade> cmbPrioridade;
    private JButton btnAdicionarTarefa;
    private JPanel pnlAdicionar;
    private JTable tblTarefas;
    private JCheckBox chkExibirFinalizadas;

    private TarefaControlador controlador;

    public TelaPrincipal() {
        configurarCampoData();
        cmbPrioridade.setModel(new DefaultComboBoxModel<>(Prioridade.values()));
        cmbPrioridade.setSelectedItem(Prioridade.TRANQUILO);

        btnAdicionarTarefa.addActionListener(e -> adicionarTarefa());
        chkExibirFinalizadas.addActionListener(e -> controlador.exibirFinalizadas(chkExibirFinalizadas.isSelected()));
    }

    public JPanel getPnlMain() {
        return pnlMain;
    }

    private void adicionarTarefa() {
        String descricao = txtDescricaoTarefa.getText().trim();
        if (descricao.isEmpty()) {
            return;
        }

        LocalDate vencimento;
        try {
            vencimento = lerDataVencimento();
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(pnlMain, "Data inválida. Use dd/mm/aaaa ou deixe vazio.");
            return;
        }

        Tarefa tarefa = new Tarefa(descricao);
        tarefa.setDataVencimento(vencimento);
        tarefa.setPrioridade((Prioridade) cmbPrioridade.getSelectedItem());
        controlador.adicionarTarefaAtiva(tarefa);
        limparCampos();
    }

    private void limparCampos() {
        txtDescricaoTarefa.setText("");
        txtDataVencimento.setValue(null);
        cmbPrioridade.setSelectedItem(Prioridade.TRANQUILO);
    }

    private void configurarCampoData() {
        try {
            MaskFormatter mascara = new MaskFormatter("##/##/####");
            mascara.setPlaceholderCharacter('_');
            txtDataVencimento.setFormatterFactory(new DefaultFormatterFactory(mascara));
        } catch (ParseException ex) {
            throw new IllegalStateException(ex);
        }
        txtDataVencimento.setFocusLostBehavior(JFormattedTextField.PERSIST);
        txtDataVencimento.setHorizontalAlignment(JTextField.CENTER);
    }

    private LocalDate lerDataVencimento() {
        String texto = txtDataVencimento.getText();
        if (texto.replaceAll("[_/ ]", "").isEmpty()) {
            return null;
        }
        return LocalDate.parse(texto, TarefaTableModel.FORMATO_DATA);
    }

    private void createUIComponents() {
        controlador = new TarefaControlador();
        tblTarefas = new JTable(controlador.getTarefaTableModel());
        tblTarefas.setRowHeight(24);
        tblTarefas.getTableHeader().setReorderingAllowed(false);
        configurarColunas();

        tblTarefas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                tratarClique(e);
            }
        });
    }

    private void configurarColunas() {
        TableColumnModel colunas = tblTarefas.getColumnModel();

        fixarLargura(colunas.getColumn(TarefaTableModel.COLUNA_FINALIZADA), 30);
        fixarLargura(colunas.getColumn(TarefaTableModel.COLUNA_VENCIMENTO), 95);
        fixarLargura(colunas.getColumn(TarefaTableModel.COLUNA_PRIORIDADE), 90);
        fixarLargura(colunas.getColumn(TarefaTableModel.COLUNA_TEMPO), 110);
        fixarLargura(colunas.getColumn(TarefaTableModel.COLUNA_LIXEIRA), 30);

        DefaultTableCellRenderer centralizado = new DefaultTableCellRenderer();
        centralizado.setHorizontalAlignment(SwingConstants.CENTER);
        colunas.getColumn(TarefaTableModel.COLUNA_VENCIMENTO).setCellRenderer(centralizado);
        colunas.getColumn(TarefaTableModel.COLUNA_TEMPO).setCellRenderer(centralizado);

        colunas.getColumn(TarefaTableModel.COLUNA_PRIORIDADE).setCellRenderer(new PrioridadeRenderer());

        DefaultTableCellRenderer lixeira = new DefaultTableCellRenderer();
        lixeira.setHorizontalAlignment(SwingConstants.CENTER);
        lixeira.setIcon(new ImageIcon(getClass().getResource("/lixeira.png")));
        colunas.getColumn(TarefaTableModel.COLUNA_LIXEIRA).setCellRenderer(lixeira);
    }

    private void fixarLargura(TableColumn coluna, int largura) {
        coluna.setMinWidth(largura);
        coluna.setMaxWidth(largura);
    }

    private void tratarClique(MouseEvent e) {
        int linha = tblTarefas.rowAtPoint(e.getPoint());
        int coluna = tblTarefas.columnAtPoint(e.getPoint());
        if (linha < 0) {
            return;
        }

        if (coluna == TarefaTableModel.COLUNA_TEMPO) {
            mostrarOpcoesTempo(linha, e);
        } else if (coluna == TarefaTableModel.COLUNA_LIXEIRA) {
            controlador.removerTarefa(linha);
        }
    }

    private void mostrarOpcoesTempo(int linha, MouseEvent e) {
        JPopupMenu menu = new JPopupMenu();
        for (String opcao : OPCOES_TEMPO) {
            JMenuItem item = new JMenuItem(opcao);
            item.addActionListener(ev -> controlador.definirTempoEstimado(linha, opcao));
            menu.add(item);
        }
        menu.addSeparator();

        JMenuItem outro = new JMenuItem("Outro...");
        outro.addActionListener(ev -> pedirOutroTempo(linha));
        menu.add(outro);

        menu.show(tblTarefas, e.getX(), e.getY());
    }

    private void pedirOutroTempo(int linha) {
        String tempo = JOptionPane.showInputDialog(pnlMain, "Tempo estimado (ex.: 45 min, 3 horas):");
        if (tempo == null) {
            return;
        }
        tempo = tempo.trim();
        if (tempo.isEmpty()) {
            JOptionPane.showMessageDialog(pnlMain, "Informe um tempo ou escolha uma das opções.");
            return;
        }
        controlador.definirTempoEstimado(linha, tempo);
    }
}