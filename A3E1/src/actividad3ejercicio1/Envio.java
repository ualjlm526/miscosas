package actividad3ejercicio1;

public class Envio {
    private String codigoBarras;
    private EstadoEnvio estado = EstadoEnvio.OFICINA;
    private String incidencia;
    CodigoRecogida codigoRecogida;
    Taquilla taquillaUsada;
    Estanteria estanteria;
    public Envio(String codigoBarras) { this.codigoBarras = codigoBarras; }
    public EstadoEnvio getEstado() { return estado; }
    public void setEstado(EstadoEnvio estado) { this.estado = estado; }
    public void registrarIncidencia(String descripcion) { incidencia = descripcion; }
}
