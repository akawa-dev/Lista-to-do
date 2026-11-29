package br.upe;

import br.upe.ui.TelaPrincipal;
import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        FlatLightLaf.setup();

        TelaPrincipal pnlMain = new TelaPrincipal();

        JFrame frame = new JFrame("ToDo");

        JMenuBar barra = new JMenuBar();
        JMenu tema = new JMenu("Tema");
        JCheckBoxMenuItem escuro = new JCheckBoxMenuItem("Modo escuro", false);
        escuro.addActionListener(e -> {
            if (escuro.isSelected()) {
                FlatDarkLaf.setup();
            } else {
                FlatLightLaf.setup();
            }
            FlatLaf.updateUI();
        });
        tema.add(escuro);
        barra.add(tema);
        frame.setJMenuBar(barra);

        frame.setContentPane(pnlMain.getPnlMain());
        frame.pack();
        frame.setVisible(true);

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    }
}