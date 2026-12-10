package actividad3ejercicio2;

import java.util.ArrayList;
import java.util.List;

/**
 * A3E2 - Analisis de acciones del NASDAQ-100.
 */
public class AnalizadorMercado {

	private int totalAcciones;
	private Accion[] acciones;

	public AnalizadorMercado(int totalAcciones) {
		this.totalAcciones = totalAcciones;
		this.acciones = new Accion[totalAcciones];
	}

	public void setAccion(int indice, Accion accion) {
		this.acciones[indice] = accion;
	}

	public int getTotalAcciones() {
		return this.totalAcciones;
	}

	public List<Accion> detectarTendencias() {
		List<Accion> enTendencia = new ArrayList<Accion>();
		int total = this.getTotalAcciones();
		for (int i = 0; i < total; i++) {
			Accion accion = this.acciones[i];
			Accion detectada = accion.detectarTendencia();
			if (detectada != null) {
				enTendencia.add(detectada);
			}
		}
		return enTendencia;
	}
}
