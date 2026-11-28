package model;

public class Riego extends OrdenJardineria implements Calcular {

    private String sistema;
    private String sector;

    public Riego(String codigo, String descripcion, int cantidadDeVisitas, String estado, String referencia, String sistema, String sector) {
        super(codigo, descripcion, cantidadDeVisitas, estado, referencia);
        this.sistema = sistema;
        this.sector = sector;
    }

    public Riego(String sistema, String sector) {
        super();
        this.sistema = "No info";
        this.sector = "No info";
    }

    public String getSistema() {
        return sistema;
    }

    public void setSistema(String sistema) {
        this.sistema = sistema;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    @Override
    public String obtenerResumen() {
        return "Riego - Código: " + getCodigo()
                + ", Descripción: " + getDescripcion()
                + ", Visitas: " + getCantidadDeVisitas()
                + ", Sistema: " + getSistema()
                + ", Sector: " + getSector()
                + ", Estado: " + getEstado();
    }

    @Override
    public double calcularValor() {
        return 0;
    }
}
