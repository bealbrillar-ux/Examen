package model;

public class Solicitante {
     private String codigo;
     private String nombre;
     private String correo;


    public Solicitante(String codigo, String nombre, String correo) {

        setCodigo(codigo);
        setNombre(nombre);
        setCorreo(correo);
    }

    public Solicitante() {
        this.codigo = "NO INFO";
        this.nombre = "NO INFO";
        this.correo = "NO INFO";
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if(codigo == null || !codigo.matches("ENT-[0-9]{4}")){
            throw  new IllegalArgumentException("Codigo inválido. Formato ENT-0001");
        }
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
