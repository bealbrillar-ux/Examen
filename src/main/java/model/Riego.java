package model;

public class Riego extends OrdenJardineria implements Calcular,Resumible {

    private String sistema;
    private String sector;

    public Riego(String codigo, String descripcion, int cantidadDeVisitas, String estado , String sistema, String sector, Solicitante solicitante) {
        super(codigo, descripcion, cantidadDeVisitas, estado,solicitante);
        setSistema(sistema);
        setSector(sector);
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
        if(sistema != null && (sistema.equalsIgnoreCase("GOTEO") || (sistema.equalsIgnoreCase("ASPERSION")))) {
            this.sistema = sistema.toUpperCase();
        } else {
            throw new IllegalArgumentException("Sistema debe ser GOTEO o ASPERSION");
        }

    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        if(sector != null && (sector.equalsIgnoreCase("EXTERIOR") || (sector.equalsIgnoreCase("INTERIOR")))) {
            this.sector = sector.toUpperCase();
        } else {
            throw new IllegalArgumentException("Sector debe ser EXTERIOR O INTERIOR");
        }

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
        double tarifa =0 ;
        double recargo = 0;
        if ("GOTEO".equals(getSistema())) {
            tarifa = 2000;
        } else if ("ASPERSION".equals(getSistema())) {
            tarifa = 3500;
        }
        if ("EXTERIOR".equals(getSector())) {
            recargo = 500;
        } else if ("INTERIOR".equals(getSector())) {
            recargo = 0;
        }

        return  getCantidadDeVisitas() * (tarifa + recargo);
    }
}
