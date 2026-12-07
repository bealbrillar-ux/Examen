package DAO;

import Conexion.ConexionMySQL;
import model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class jardineriaMySQLDAO implements JardineriaDAO {

    private int tipo(OrdenJardineria jar) {
        if (jar instanceof Poda) return 1;
        if (jar instanceof Riego) return 2;
        throw new PersistenciaException("Tipo de orden no admitido.");
    }

    private OrdenJardineria mapear(ResultSet rs) throws SQLException {
        String codigo = rs.getString("codigo");
        String descripcion = rs.getString("descripcion");
        int visitas = rs.getInt("cantidad_visitas");
        String estado = rs.getString("estado");
        int tipo = rs.getInt("tipo");

        Solicitante sol = new Solicitante();
        sol.setCodigo(rs.getString("codigo_solicitante"));
        sol.setNombre(rs.getString("nombre"));
        sol.setCorreo(rs.getString("correo"));

        if (tipo == 1) {
            int plantas = rs.getInt("plantas");
            String altura = rs.getString("altura");
            return new Poda(codigo, descripcion, visitas, estado, plantas, altura, sol);
        } else if (tipo == 2) {
            String sistema = rs.getString("sistema");
            String sector = rs.getString("sector");
            return new Riego(codigo, descripcion, visitas, estado, sistema, sector, sol);
        }
        throw new PersistenciaException("Tipo de orden no admitido.");
    }

    private void asignar(PreparedStatement ps, OrdenJardineria item) throws SQLException {
        ps.setString(1, item.getCodigo());
        ps.setString(2, item.getDescripcion());
        ps.setInt(3, item.getCantidadDeVisitas());
        ps.setString(4, item.getEstado());
        ps.setInt(5, tipo(item));
        ps.setString(6, item.getSolicitante().getCodigo());
        if (item instanceof Poda poda) {
            ps.setInt(7, poda.getPlantas());
            ps.setString(8, poda.getAltura());
            ps.setNull(9, Types.VARCHAR);
            ps.setNull(10, Types.VARCHAR);
        } else if (item instanceof Riego riego) {
            ps.setNull(7, Types.INTEGER);
            ps.setNull(8, Types.VARCHAR);
            ps.setString(9, riego.getSistema());
            ps.setString(10, riego.getSector());
        }
    }

    @Override
    public List<OrdenJardineria> listar() {
        List<OrdenJardineria> datos = new ArrayList<>();
        String sql = "SELECT o.codigo, o.descripcion, o.cantidad_visitas, "
                + "o.estado, o.tipo, o.codigo_solicitante, "
                + "o.plantas, o.altura, o.sistema, o.sector, "
                + "s.nombre, s.correo "
                + "FROM orden_jardineria o "
                + "INNER JOIN solicitante s "
                + "ON o.codigo_solicitante = s.codigo "
                + "ORDER BY o.codigo";
        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                datos.add(mapear(rs));
            }
            return datos;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar", e);
        }
    }

    @Override
    public void guardar(OrdenJardineria item) {
        String sqlSol = "INSERT INTO solicitante (codigo, nombre, correo) VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE nombre = VALUES(nombre), correo = VALUES(correo)";
        String sqlOrden = "INSERT INTO orden_jardineria "
                + "(codigo, descripcion, cantidad_visitas, estado, tipo, "
                + "codigo_solicitante, plantas, altura, sistema, sector) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = ConexionMySQL.abrir()) {
            cn.setAutoCommit(false);
            try (PreparedStatement psSol = cn.prepareStatement(sqlSol);
                 PreparedStatement psOrd = cn.prepareStatement(sqlOrden)) {

                Solicitante s = item.getSolicitante();
                psSol.setString(1, s.getCodigo());
                psSol.setString(2, s.getNombre());
                psSol.setString(3, s.getCorreo());
                psSol.executeUpdate();

                asignar(psOrd, item);
                psOrd.executeUpdate();

                cn.commit();
            } catch (SQLException e) {
                cn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al guardar: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(OrdenJardineria item) {
        String sql = "UPDATE orden_jardineria SET " +
                "descripcion=?, cantidad_visitas=?, estado=?, tipo=?, " +
                "codigo_solicitante=?, plantas=?, altura=?, sistema=?, sector=? " +
                "WHERE codigo=?";
        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, item.getDescripcion());
            ps.setInt(2, item.getCantidadDeVisitas());
            ps.setString(3, item.getEstado());
            ps.setInt(4, tipo(item));
            ps.setString(5, item.getSolicitante().getCodigo());
            if (item instanceof Poda poda) {
                ps.setInt(6, poda.getPlantas());
                ps.setString(7, poda.getAltura());
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.VARCHAR);
            } else if (item instanceof Riego riego) {
                ps.setNull(6, Types.INTEGER);
                ps.setNull(7, Types.VARCHAR);
                ps.setString(8, riego.getSistema());
                ps.setString(9, riego.getSector());
            }
            ps.setString(10, item.getCodigo());
            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("Código inexistente");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar", e);
        }
    }
    @Override
    public void eliminar(String codigo) {
        String sql = "DELETE FROM orden_jardineria WHERE codigo=?";
        try (Connection cn = ConexionMySQL.abrir();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("Código inexistente");
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar", e);
        }
    }
}