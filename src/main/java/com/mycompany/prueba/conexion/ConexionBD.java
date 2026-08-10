package com.mycompany.prueba.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/ruta_opita";
    private static final String USUARIO = "root";
    private static final String CLAVE = "123456";

    public static Connection obtenerConexion() {

        try {
            return DriverManager.getConnection(URL, USUARIO, CLAVE);

        } catch (SQLException e) {

            System.out.println("Error de conexion: " + e.getMessage());
            return null;
        }
    }
}