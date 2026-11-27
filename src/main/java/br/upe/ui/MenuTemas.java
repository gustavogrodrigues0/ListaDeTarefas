package br.upe.ui;

import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.intellijthemes.FlatHighContrastIJTheme;

import javax.swing.*;
import java.awt.*;

public class MenuTemas extends JMenuBar {

    public MenuTemas() {
        JRadioButtonMenuItem itemClaro = new JRadioButtonMenuItem("Claro", true);
        JRadioButtonMenuItem itemEscuro = new JRadioButtonMenuItem("Escuro");
        JRadioButtonMenuItem itemContraste = new JRadioButtonMenuItem("Alto contraste");

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(itemClaro);
        grupo.add(itemEscuro);
        grupo.add(itemContraste);

        itemClaro.addActionListener(e -> aplicarTema(new FlatLightLaf()));
        itemEscuro.addActionListener(e -> aplicarTema(new FlatDarkLaf()));
        itemContraste.addActionListener(e -> aplicarTema(new FlatHighContrastIJTheme()));

        JMenu menuTema = new JMenu("Tema");
        menuTema.add(itemClaro);
        menuTema.add(itemEscuro);
        menuTema.add(itemContraste);

        add(menuTema);
    }

    private void aplicarTema(LookAndFeel tema) {
        try {
            UIManager.setLookAndFeel(tema);
            FlatLaf.updateUI();
        } catch (UnsupportedLookAndFeelException ex) {
            JOptionPane.showMessageDialog(this, "Não foi possível aplicar o tema.",
                    "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
