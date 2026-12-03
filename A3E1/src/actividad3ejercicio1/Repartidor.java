package actividad3ejercicio1;

public class Repartidor {
    private String identificador;
    public Repartidor(String identificador) { this.identificador = identificador; }
    public CodigoRecogida depositarEnLocker(Envio envio, Locker locker) {
        CodigoRecogida codigoRecogida = null;
        Taquilla taquilla = locker.obtenerTaquillaDisponible();
        if (taquilla != null) {
            taquilla.depositarEnvio(envio);
            codigoRecogida = new CodigoRecogida(envio);
            envio.setEstado(EstadoEnvio.LOCKER);
        } else {
            envio.registrarIncidencia("No se ha podido realizar el deposito");
        }
        return codigoRecogida;
    }
}
