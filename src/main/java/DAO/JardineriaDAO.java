package DAO;

import java.io.IOException;
import java.util.ArrayList;

public interface JardineriaDAO<T> {

    ArrayList<T> leer() throws IOException;
    public void guardar(ArrayList<T> jardineria) throws IOException;
}
