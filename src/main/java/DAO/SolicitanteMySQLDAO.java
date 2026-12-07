package DAO;

import Conexion.ConexionMySQL;
import model.Solicitante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SolicitanteMySQLDAO implements SolicitanteDAO {

    private Solicitante mapear(ResultSet rs) throws SQLException {
        return new Solicitante(
                rs.getString("codigo"),
                rs.getString("nombre"),
                rs.getString("correo"));
    }

    @Override
    public Solicitante buscarPorNombreYCorreo(String nombre, String correo) {
        String sql = "SELECT codigo, nombre, correo FROM solicitante "
                + "WHERE nombre = ? AND correo = ?";
        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, correo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar solicitante", e);
        }
    }

    @Override
    public Solicitante buscarPorCodigo(String codigo) {
        String sql = "SELECT codigo, nombre, correo FROM solicitante WHERE codigo = ?";
        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar solicitante por código", e);
        }
    }

    @Override
    public boolean existeCodigo(String codigo) {
        return existe("SELECT 1 FROM solicitante WHERE codigo = ?", codigo);
    }

    @Override
    public boolean existeCorreo(String correo) {
        return existe("SELECT 1 FROM solicitante WHERE correo = ?", correo);
    }

    private boolean existe(String sql, String valor) {
        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, valor);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar solicitante", e);
        }
    }

    @Override
    public void guardar(Solicitante s) {
        String sql = "INSERT INTO solicitante (codigo, nombre, correo) VALUES (?, ?, ?)";
        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, s.getCodigo());
            ps.setString(2, s.getNombre());
            ps.setString(3, s.getCorreo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar solicitante: " + e.getMessage(), e);
        }
    }
}
