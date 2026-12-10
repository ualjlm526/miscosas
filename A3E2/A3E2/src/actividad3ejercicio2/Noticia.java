package actividad3ejercicio2;

import java.util.Date;

/**
 * A3E2 - Noticia asociada a una accion.
 */
public class Noticia {

	private String titular;
	private Date fecha;
	private Sentimiento sentimiento;

	public Noticia(String titular, Date fecha, Sentimiento sentimiento) {
		this.titular = titular;
		this.fecha = fecha;
		this.sentimiento = sentimiento;
	}

	public String getTitular() {
		return this.titular;
	}

	public Date getFecha() {
		return this.fecha;
	}

	public Sentimiento getSentimiento() {
		return this.sentimiento;
	}
}
