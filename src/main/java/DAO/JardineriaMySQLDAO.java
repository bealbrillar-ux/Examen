package DAO;
import Conexion.ConexionMySQL;
import model.*;
import java.sql.*;
import java.util.*;

public class jardineriaMySQLDAO implements jardineriaDAO {

}
    private Entidad mapear(ResultSet rs) throws SQLException {
        String codigo = rs.getString("codigo");
        String nombre = rs.getString("nombre");
        String detalle = rs.getString("detalle");
        double precioBase = rs.getDouble("precio_base");
        int tipo = rs.getInt("id_tipo");
        if (tipo == 1) {
            return new ClaseTipo1(codigo, nombre, precioBase, detalle);
        } else {
            return new ClaseTipo2(codigo, nombre, precioBase, detalle);
        }
    }

    private int idTipo(Entidad v) {
        if (v instanceof ClaseTipo1) {
            return 1;
        } else {
            return 2;
        }
    }
