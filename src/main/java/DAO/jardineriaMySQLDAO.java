package DAO;

import Conexion.ConexionMySQL;
import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class jardineriaMySQLDAO implements JardineriaDAO {

    //TIPO
    private int tipoId(OrdenJardineria jar) {
        if (jar instanceof Poda) return 1;
        if (jar instanceof Riego) return 2;
        throw new PersistenciaException("Tipo de material no admitido.");
    }

    @Override
    public List<OrdenJardineria> listar() {
        List<OrdenJardineria> lista = new ArrayList<>();
        try {
            Connection cn = ConexionMySQL.abrir();
            String query = "SELECT * FROM tabla"; // <--- como se llama la tabla de los datos? y las de los tipos? AGREGAR QUERY
            PreparedStatement ps = cn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String tipo = rs.getString("tipo");
                OrdenJardineria jar;
                if (tipo.equals("Poda")) {
                    jar = new Poda(rs.getString("codigo"), rs.getString("descripcion"), rs.getInt("cantidadDeVisitas"),
                            rs.getString("estado"), rs.getInt("plantas"), rs.getString("altura"),
                            rs.getObject("codigo_solicitante", Solicitante.class));
                } else if (tipo.equals("Riego")) {
                    jar = new Riego(rs.getString("codigo"), rs.getString("descripcion"), rs.getInt("cantidadDeVisitas"),
                            rs.getString("estado"), rs.getString("sistema"), rs.getString("sector"),
                            rs.getObject("codigo_solicitante", Solicitante.class));
                } else {
                    throw new PersistenciaException("Tipo de material no admitido.");
                }
                lista.add(jar);
            }
        } catch (SQLException error) {
            throw new RuntimeException("Error al ejecutar el listar", error);
        }
        return lista;
    }

    @Override
    public void guardar(OrdenJardineria item) {
        try {
            Connection cn = ConexionMySQL.abrir();
            String query = "INSERT INTO tabla"; // <--- como se llama la tabla de los datos? y las de los tipos? AGREGAR QUERY
            PreparedStatement ps = cn.prepareStatement(query);
            //ps.setString(1, item.getCodigo()); <--- ver orden y datos
            //ps.setString(2, item.getNombre());
            //ps.setDouble(3, item.getPrecioBase());
            //ps.setString(4, item.getDetalle());
            //ps.setInt(5, tipoId(item));
            //ps.executeUpdate();
        } catch (SQLException error) {
            throw new RuntimeException("Error al guardar elementos",error);
        }
    }

    @Override
    public void actualizar(OrdenJardineria item) {
        try {
            Connection cn = ConexionMySQL.abrir();
            String query = "UPDATE tabla"; // <--- como se llama la tabla de los datos? y las de los tipos? AGREGAR QUERY
            PreparedStatement ps = cn.prepareStatement(query);
            //ps.setString(1, item.getNombre());
            //ps.setDouble(2, item.getPrecioBase());
            //ps.setString(3, item.getDetalle());
            //ps.setInt(4, tipoId(item));
            //ps.setString(5, item.getCodigo());
            //ps.executeUpdate();
        } catch (SQLException error) {
            throw new RuntimeException("Error al actualizar",error);
        }
    }

    @Override
    public void eliminar(String codigo) {
        try {
            Connection cn = ConexionMySQL.abrir();
            String query = "DELETE FROM tabla"; // <--- como se llama la tabla de los datos? y las de los tipos? AGREGAR QUERY
            PreparedStatement ps = cn.prepareStatement(query);
            //ps.setString(1, codigo);
            //ps.executeUpdate();
        } catch (SQLException error) {
            throw new RuntimeException("Error al eliminar",error);
        }
    }
}
