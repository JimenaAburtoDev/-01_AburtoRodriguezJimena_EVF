package org.example.vista;

import javax.swing.*;

public class FrmPrincipal extends JFrame {

    public FrmPrincipal() {
        setTitle("Sistema de Registro de Incidencias");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton btnIncidencias = new JButton("Gestión de Incidencias");
        btnIncidencias.addActionListener(e -> new FrmIncidencia().setVisible(true));

        add(btnIncidencias);
    }

    public static void main(String[] args) {
        new FrmPrincipal().setVisible(true);
    }
}