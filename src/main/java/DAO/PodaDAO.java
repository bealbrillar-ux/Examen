package DAO;
import Conexion.ConexionMySQL;
import model.Poda;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PodaDAO implements JardineriaDAO<Poda> {

    private Poda mapear(ResultSet rs) throws SQLException {
        // String codigo = rs.getString("codigo");
        int tipo = rs.getInt("tipo");
        if (tipo==1){
            return new Poda()
        }else{
            return new Poda()
        }

        return null;
    }

    @Override
    public ArrayList<Poda> leer() throws IOException {
        ArrayList<Poda> datos = new ArrayList<>();
        String sql = "SELECT  FROM tabla";
        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                datos.add(mapear(rs));
            }
            return datos;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public void guardar(ArrayList<Poda> jardineria) throws IOException {

    }
}
