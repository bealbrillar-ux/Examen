package DAO;

import model.OrdenJardineria;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public interface JardineriaDAO<T> {

    List<OrdenJardineria> listar();

    void guardar(OrdenJardineria item);

    void actualizar(OrdenJardineria item);

    void eliminar(String codigo);

}
