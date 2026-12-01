package Conexion;

import java.sql.*;

public class ConexionMySQL {
    private static final String URL =
            "jdbc:mysql://localhost:3306/verde_urbano" +
                    "?useSSL=false&serverTimezone=America/Santiago";
    private static final String USUARIO = "alumno_java";
    private static final String CLAVE = "Duoc2026";

    private ConexionMySQL() {}

    public static Connection abrir() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}

