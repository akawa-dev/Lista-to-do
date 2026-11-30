package br.upe.ui;

import br.upe.model.Prioridade;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class PrioridadeRenderer extends DefaultTableCellRenderer {

    private static final Color VERMELHO = new Color(231, 76, 60);
    private static final Color AMARELO = new Color(241, 196, 15);
    private static final Color VERDE = new Color(46, 204, 113);

    public PrioridadeRenderer() {
        setHorizontalAlignment(SwingConstants.CENTER);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                   boolean hasFocus, int row, int column) {
        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        if (isSelected) {
            return this;
        }

        Prioridade prioridade = (Prioridade) value;
        switch (prioridade) {
            case URGENTE:
                setBackground(VERMELHO);
                setForeground(Color.WHITE);
                break;
            case ATENCAO:
                setBackground(AMARELO);
                setForeground(Color.BLACK);
                break;
            default:
                setBackground(VERDE);
                setForeground(Color.BLACK);
                break;
        }
        return this;
    }
}