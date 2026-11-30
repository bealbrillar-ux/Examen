package DAO;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Poda;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class PodaDAO implements JardineriaDAO<Poda> {

    private final String nombreArchivo = "JardineriaPoda.json";
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    @Override
    public ArrayList<Poda> leer() throws IOException {
        ArrayList<Poda> lista = new ArrayList<Poda>();
        File archivo = new File(nombreArchivo);
        if (!archivo.exists()) {
            return lista;
        }
        try (FileReader lector = new FileReader(archivo)) {
            Poda[]datos =gson.fromJson(lector,Poda[].class);
            if (datos != null) {
                for (Poda v : datos) {
                    lista.add(v);
                }
            }
        }catch (RuntimeException error){
            throw new IOException("Archivo JardineriaPoda.json no encontrado"+
                    error.getMessage(),error);
        }
        return lista;
    }

    @Override
    public void guardar(ArrayList<Poda> jardineria) throws IOException {

    }
}
