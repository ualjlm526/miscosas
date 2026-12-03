package actividad3ejercicio1;

public class RobotDistribucion {
    private String identificador;
    public RobotDistribucion(String identificador) { this.identificador = identificador; }
    public int rotarPaquetes(Oficina oficina) {
        return oficina.rotarPaquetes();
    }
}
