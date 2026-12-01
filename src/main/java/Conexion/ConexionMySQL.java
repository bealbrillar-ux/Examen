package Conexion;

import java.sql.*;

public class ConexionMySQL {
    private static final String URL =
            "jdbc:mysql://localhost:3306/NOMBRE_BASE_DATOS" +
                    "?useSSL=false&serverTimezone=America/Santiago";
    private static final String USUARIO = "USUARIO_MYSQL";
    private static final String CLAVE = "CLAVE_MYSQL";

    private ConexionMySQL() {}

    public static Connection abrir() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}

