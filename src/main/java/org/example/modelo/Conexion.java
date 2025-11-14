package org.example.modelo;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private final String URL = "jdbc:mysql://localhost:3306/bd_incidencias";
    private final String USER = "root";
    private final String PASS = "";

    public Connection conectar() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        }

        return con;
    }
}
