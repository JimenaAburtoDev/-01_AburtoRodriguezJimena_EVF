package org.example;

import javax.swing.SwingUtilities;
import org.example.vista.FrmPrincipal;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FrmPrincipal principal = new FrmPrincipal();
            principal.setVisible(true);
        });
    }
}