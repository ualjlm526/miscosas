package actividad3ejercicio1;

import java.util.ArrayList;
import java.util.List;
public class Estanteria {
    private int numero;
    private int totalEnvios;
    private List<Envio> envios = new ArrayList<>();
    Oficina oficinaAsociada;
    Estanteria estanteriaSiguiente;
    // Evita procesar dos veces los envios trasladados en la misma rotacion.
    private int recibidosEnRotacion;
    public Estanteria(int numero) { this.numero = numero; }
    public void agregarEnvio(Envio envio) {
        envios.add(envio);
        totalEnvios++;
        envio.estanteria = this;
    }
    public void retirarEnvio(Envio envio) {
        if (!envios.remove(envio)) throw new IllegalArgumentException("Envio no encontrado");
        totalEnvios--;
        envio.estanteria = null;
    }
    public int getTotalEnvios() { return totalEnvios; }
    public int rotarPaquetes() {
        int pendientes = getTotalEnvios() - recibidosEnRotacion;
        recibidosEnRotacion = 0;
        int movidosEstanteria = 0;
        for (int j = 0; j < pendientes; j++) {
            Envio envio = envios.get(0);
            if (numero != 5) {
                retirarEnvio(envio);
                estanteriaSiguiente.agregarEnvio(envio);
                estanteriaSiguiente.recibidosEnRotacion++;
                movidosEstanteria++;
            } else {
                envio.setEstado(EstadoEnvio.DEVOLUCION);
                retirarEnvio(envio);
            }
        }
        return movidosEstanteria;
    }
}
