package DAO;

import model.Solicitante;

public interface SolicitanteDAO {

    Solicitante buscarPorNombreYCorreo(String nombre, String correo);

    Solicitante buscarPorCodigo(String codigo);

    boolean existeCodigo(String codigo);

    boolean existeCorreo(String correo);

    void guardar(Solicitante solicitante);

}
