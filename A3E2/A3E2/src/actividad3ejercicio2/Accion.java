package actividad3ejercicio2;

import java.util.ArrayList;
import java.util.List;

/**
 * A3E2 - Accion del NASDAQ-100 con sus noticias asociadas.
 */
public class Accion {

	private String nombre;
	private Sentimiento tendencia;
	private int totalNoticias;
	private List<Noticia> noticias;

	public Accion(String nombre) {
		this.nombre = nombre;
		this.noticias = new ArrayList<Noticia>();
		this.totalNoticias = 0;
	}

	public void agregarNoticia(Noticia noticia) {
		this.noticias.add(noticia);
		this.totalNoticias = this.noticias.size();
	}

	public List<Noticia> getNoticias() {
		return this.noticias;
	}

	public int getTotalNoticias() {
		return this.totalNoticias;
	}

	public String getNombre() {
		return this.nombre;
	}

	public Sentimiento getTendencia() {
		return this.tendencia;
	}

	public void setTendencia(Sentimiento sentimiento) {
		this.tendencia = sentimiento;
	}

	/**
	 * Comprueba las noticias de la accion en orden inverso (de la mas reciente
	 * a la mas antigua) y detecta si hay una racha de al menos tres noticias
	 * con el mismo sentimiento no neutro. En ese caso registra la tendencia y
	 * devuelve la propia accion; si no, devuelve null.
	 */
	public Accion detectarTendencia() {
		int total = this.getTotalNoticias();
		Sentimiento referencia = null;
		int racha = 0;
		boolean primera = true;
		boolean seguir = true;
		for (int j = total - 1; j >= 0 && seguir; j--) {
			Noticia noticia = this.noticias.get(j);
			Sentimiento sentimiento = noticia.getSentimiento();
			if (sentimiento != Sentimiento.NEUTRO) {
				if (primera) {
					referencia = sentimiento;
					racha = 1;
					primera = false;
				} else if (sentimiento == referencia) {
					racha = racha + 1;
				} else {
					seguir = false;
				}
			}
		}
		if (racha >= 3) {
			this.setTendencia(referencia);
			return this;
		}
		return null;
	}
}
