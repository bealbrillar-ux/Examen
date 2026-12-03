package model;

public abstract class   OrdenJardineria {

    private String codigo;
    private String descripcion;
    private int cantidadDeVisitas;
    private String estado;
    private Solicitante solicitante;



    public OrdenJardineria(String codigo, String descripcion, int cantidadDeVisitas, String estado, Solicitante solicitante) {

        setCodigo(codigo);

        setDescripcion(descripcion);
        setCantidadDeVisitas(cantidadDeVisitas);
        asignarEstado(estado);
        setSolicitante(solicitante);
    }



    public String getCodigo() {
        return codigo;
    }

    private void setCodigo(String codigo) {
        if (codigo == null || !codigo.matches("JAR-[0-9]{4}")) {
            throw new IllegalArgumentException("El código debe tener el formato JAR-0000.");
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

        if ("FINALIZADA".equals(this.estado)) {
            throw new IllegalStateException("Una orden finalizada no puede modificarse");
        }

        if (this.estado.equalsIgnoreCase(estado)) {
            return;
        }

        boolean iniciaProceso = "PENDIENTE".equals(this.estado)
                && "EN PROCESO".equalsIgnoreCase(estado);

        boolean finalizaOrden = "EN PROCESO".equals(this.estado)
                && "FINALIZADA".equalsIgnoreCase(estado);

        if (!iniciaProceso && !finalizaOrden) {
            throw new IllegalStateException("Solo se permite avanzar al estado siguiente.");
        }

        asignarEstado(estado);
    }

    private void asignarEstado(String estado) {
        if ("PENDIENTE".equalsIgnoreCase(estado)
                || "EN PROCESO".equalsIgnoreCase(estado)
                || "FINALIZADA".equalsIgnoreCase(estado)) {
            this.estado = estado.toUpperCase();
        } else {
            throw new IllegalArgumentException(
                    "El estado debe ser PENDIENTE, EN PROCESO o FINALIZADA.");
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
