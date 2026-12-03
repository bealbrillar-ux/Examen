package model;

public class Poda extends OrdenJardineria implements Resumible {

    private int plantas;
    private String altura;

    public Poda(String codigo, String descripcion, int cantidadDeVisitas,
        String estado , int plantas, String altura, Solicitante solicitante) {
            super(codigo, descripcion, cantidadDeVisitas, estado,solicitante);
            setPlantas(plantas);
            setAltura(altura);

    }

    public Poda(String codigo, String descripcion, int cantidadDeVisitas,
             int plantas, String altura, Solicitante solicitante) {

        this(codigo,descripcion,cantidadDeVisitas,"PENDIENTE", plantas,altura,solicitante);
    }



    public int getPlantas() {
        return plantas;
    }

    public void setPlantas(int plantas) {
        if(plantas >= 1 && plantas <= 500) {
            this.plantas = plantas;
        } else {
            throw new IllegalArgumentException("Plantas debe estar entre 1 y 500");
        }

    }

    public String getAltura() {
        return altura;
    }

    public void setAltura(String altura) {
         if(altura != null && (altura.equalsIgnoreCase("ALTA") || (altura.equalsIgnoreCase("BAJA")))) {
             this.altura = altura.toUpperCase();
         } else {
             throw new IllegalArgumentException("Altura debe ser ALTA o BAJA");
         }
    }

    @Override
    public String obtenerResumen() {
        return "Poda - Código: " + getCodigo()
                + ", Descripción: " + getDescripcion()
                + ", Visitas: " + getCantidadDeVisitas()
                + ", Plantas: " + getPlantas()
                + ", Altura: " + getAltura()
                + ", Estado: " + getEstado();
    }

    @Override
    public double calcularValor() {
        double valor = 0;
        if("ALTA".equals(getAltura())) {
            valor = getCantidadDeVisitas() * getPlantas() * 150;
        } else if ("BAJA".equals(getAltura())) {
            valor = getCantidadDeVisitas() * getPlantas() * 50;

        }
            return valor;
    }

}
