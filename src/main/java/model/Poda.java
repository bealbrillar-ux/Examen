package model;

public class Poda extends OrdenJardineria implements Calcular {

    private int plantas;
    private String altura;

    public Poda(String codigo, String descripcion, int cantidadDeVisitas,
                String estado, String referencia, int plantas, String altura) {
        super(codigo, descripcion, cantidadDeVisitas, estado, referencia);
        this.plantas = plantas;
        this.altura = altura;
    }

    public Poda(int plantas, String altura) {
        super();
        this.plantas = 0;
        this.altura = "No info";
    }

    public int getPlantas() {
        return plantas;
    }

    public void setPlantas(int plantas) {
        this.plantas = plantas;
    }

    public String getAltura() {
        return altura;
    }

    public void setAltura(String altura) {
        this.altura = altura;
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
        return 0;
    }
}
