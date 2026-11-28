package model;

public class Poda extends OrdenJardineria {

    private int platas;
    private String altura;

    public Poda(String codigo, String descripcion, int cantidadDeVisitas, String estado, String referencia, int platas, String altura) {
        super(codigo, descripcion, cantidadDeVisitas, estado, referencia);
        this.platas = platas;
        this.altura = altura;
    }

    public Poda(int platas, String altura) {
        super();
        this.platas = 0;
        this.altura = "No info";
    }

    public int getPlatas() {
        return platas;
    }

    public void setPlatas(int platas) {
        this.platas = platas;
    }

    public String getAltura() {
        return altura;
    }

    public void setAltura(String altura) {
        this.altura = altura;
    }

    @Override
    public void obtenerResumen() {

    }
}
