
package Repository;

import DAO.JardineriaDAO;
import DAO.jardineriaMySQLDAO;
import model.OrdenJardineria;

import java.util.List;

public class Repository {

    private final JardineriaDAO dao;

    public Repository() {
        this.dao = new jardineriaMySQLDAO();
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
