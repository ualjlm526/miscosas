package actividad3ejercicio1;

import java.util.ArrayList;
import java.util.List;
public class Locker {
    private String codigo;
    private List<Taquilla> taquillas = new ArrayList<>();
    public Locker(String codigo, int cantidad) {
        if (cantidad < 10 || cantidad > 50) throw new IllegalArgumentException("10 a 50 taquillas");
        this.codigo = codigo;
        for (int i = 0; i < cantidad; i++) taquillas.add(new Taquilla(i + 1));
    }
    public Taquilla obtenerTaquillaDisponible() {
        Taquilla taquilla = null;
        int i = 0;
        while (i < taquillas.size() && taquilla == null) {
            boolean ocupada = taquillas.get(i).isOcupada();
            if (!ocupada) taquilla = taquillas.get(i);
            i++;
        }
        return taquilla;
    }
}
