package br.upe;

import br.upe.ui.TelaPrincipal;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> abrirJanela());
    }

    private static void abrirJanela() {
        FlatLightLaf.setup();

        TelaPrincipal tela = new TelaPrincipal();

        JFrame frame = new JFrame("ToDo");
        frame.setJMenuBar(criarMenuTema());
        frame.setContentPane(tela.getPnlMain());
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static JMenuBar criarMenuTema() {
        JCheckBoxMenuItem modoEscuro = new JCheckBoxMenuItem("Modo escuro");
        modoEscuro.addActionListener(e -> {
            if (modoEscuro.isSelected()) {
                FlatDarkLaf.setup();
            } else {
                FlatLightLaf.setup();
            }
            FlatLaf.updateUI();
        });

        JMenu menuTema = new JMenu("Tema");
        menuTema.add(modoEscuro);

        JMenuBar barra = new JMenuBar();
        barra.add(menuTema);
        return barra;
    }
}