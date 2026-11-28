package model;

public abstract class OrdenJardineria {

    private String codigo;
    private String descripcion;
    private int cantidadDeVisitas;
    private String estado;
    private String referencia;

    public OrdenJardineria(String codigo, String descripcion, int cantidadDeVisitas, String estado, String referencia) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantidadDeVisitas = cantidadDeVisitas;
        this.estado = estado;
        this.referencia = referencia;
    }

    public OrdenJardineria() {
        this.codigo = "No info";
        this.descripcion = "No info";
        this.cantidadDeVisitas = 0;
        this.estado = "Pendiente";
        this.referencia = "No info";
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidadDeVisitas() {
        return cantidadDeVisitas;
    }

    public void setCantidadDeVisitas(int cantidadDeVisitas) {
        this.cantidadDeVisitas = cantidadDeVisitas;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public abstract String obtenerResumen();

}
