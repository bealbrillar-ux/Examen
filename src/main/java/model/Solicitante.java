package model;

public class Solicitante {
     private String codigo;
     private String nombre;
     private String correo;
    private static int contador = 1;

    public Solicitante(String codigo, String nombre, String correo) {

        this.codigo = String.format("ENT-%04d", contador);
        contador++;

        this.nombre = nombre;
        this.correo = correo;
    }

    public Solicitante() {
        this.codigo = "NO INFO";
        this.nombre = "NO INFO";
        this.correo = "NO INFO";
    }

    public String getCodigo() {
        return codigo;
    }
    // falta validación codigo
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre obligatorio");
        }
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.isBlank() || !correo.contains("@") || !correo.contains(".") || correo.contains(" ")) {
            throw  new IllegalArgumentException("Correo inválido");
        }
        this.correo = correo;
    }



}
