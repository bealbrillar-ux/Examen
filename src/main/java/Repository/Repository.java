
package Repository;

import Conexion.ConexionMySQL;
import DAO.JardineriaDAO;
import DAO.SolicitanteDAO;
import DAO.SolicitanteMySQLDAO;
import DAO.jardineriaMySQLDAO;
import model.OrdenJardineria;
import model.Solicitante;

import java.util.List;

public class Repository {

    private final JardineriaDAO dao;
    private final SolicitanteDAO sdao;

    public Repository() {
        this.dao = new jardineriaMySQLDAO();
        this.sdao = new SolicitanteMySQLDAO();
    }

    public Solicitante validarSolicitante(String codigo, String nombre, String correo) {

        Solicitante ingresado = new Solicitante(codigo, nombre, correo);
        Solicitante existente = sdao.buscarPorNombreYCorreo(
                ingresado.getNombre(), ingresado.getCorreo());

        if (existente != null) {
            if (!existente.getCodigo().equals(ingresado.getCodigo())) {
                throw new IllegalArgumentException(
                        "El solicitante ya está registrado. Debe ingresar su código de usuario.");
            }
            return existente;
        }

        if (sdao.existeCorreo(ingresado.getCorreo())) {
            throw new IllegalArgumentException(
                    "El correo ya está registrado con otro nombre.");
        }
        if (sdao.existeCodigo(ingresado.getCodigo())) {
            throw new IllegalArgumentException(
                    "El código " + ingresado.getCodigo() + " ya está en uso.");
        }
        return ingresado;
    }

    public List<OrdenJardineria> listar() {
        return dao.listar();
    }

    public void guardar(OrdenJardineria orden) {
        dao.guardar(orden);
    }

    public void actualizar(OrdenJardineria orden) {
        dao.actualizar(orden);
    }

    public void eliminar(String codigo) {
        dao.eliminar(codigo);
    }

    public String generarCodigoOrden() {

        int mayor = 0;
        for (OrdenJardineria orden : dao.listar()) {
            String codigo = orden.getCodigo();
            if (codigo != null && codigo.matches("JAR-\\d{4}")) {
                int numero = Integer.parseInt(codigo.substring(4));
                if (numero > mayor) {
                    mayor = numero;
                }
            }
        }
        if (mayor >= 9999) {
            throw new IllegalStateException(
                    "Se agotaron los códigos de órdenes."
            );
        }
        return String.format("JAR-%04d", mayor + 1);
    }
}
