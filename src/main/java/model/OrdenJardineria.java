package model;

public abstract class   OrdenJardineria {

    private String codigo;
    private String descripcion;
    private int cantidadDeVisitas;
    private String estado;
    private Solicitante solicitante;

    private static int contador = 1;

    public OrdenJardineria(String codigo, String descripcion, int cantidadDeVisitas, String estado, Solicitante solicitante) {

        this.codigo = String.format("JAR-%04d", contador);
        contador++;

        setDescripcion(descripcion);
        setCantidadDeVisitas(cantidadDeVisitas);
        setEstado(estado);
        this.solicitante = solicitante;
    }

    public OrdenJardineria() {
        this.codigo = "No info";
        this.descripcion = "No info";
        this.cantidadDeVisitas = 0;
        this.estado = "PENDIENTE";
        this.solicitante = null;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || !codigo.startsWith("ENT-") || codigo.length() != 8) {
            throw new IllegalArgumentException("Código inválido");
        }
        for (int i = 4; i < 8; i++) {
            if (!Character.isDigit(codigo.charAt(i))) {
                throw new IllegalArgumentException("Debe contener cuatro dígitos.");
            }
        }

        this.codigo = codigo;
    }
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("descripcion no debe estar vacía.");
        }
        this.descripcion = descripcion;
    }

    public int getCantidadDeVisitas() {
        return cantidadDeVisitas;
    }

    public void setCantidadDeVisitas(int cantidadDeVisitas) {
        if(cantidadDeVisitas >= 1 && cantidadDeVisitas <= 100) {
            this.cantidadDeVisitas = cantidadDeVisitas;
        } else {
            throw new IllegalArgumentException("La cantidad de visitas debe estar entre 1 y 100");
        }
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if(estado != null && (estado.equalsIgnoreCase("PENDIENTE") || (estado.equalsIgnoreCase("EN PROCESO")
                || (estado.equalsIgnoreCase("FINALIZADA"))))){
            this.estado = estado.toUpperCase();
        } else {
            throw new IllegalArgumentException("El estado debe ser PENDIENTE, EN PROCESO o FINALIZADA");
        }
    }

    public Solicitante getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(Solicitante solicitante) {
        if (solicitante != null) {
            this.solicitante = solicitante;
        }else {
            throw new IllegalArgumentException("El solicitante no puede estar vacío.");
        }
    }

    public abstract double calcularValor();
}
