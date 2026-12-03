package actividad3ejercicio1;

public class Taquilla {
    private int numero;
    private boolean ocupada;
    private Envio envioDepositado;
    public Taquilla(int numero) { this.numero = numero; }
    public boolean isOcupada() { return ocupada; }
    public void depositarEnvio(Envio envio) {
        if (ocupada) throw new IllegalStateException("Taquilla ocupada");
        envioDepositado = envio;
        ocupada = true;
        envio.taquillaUsada = this;
    }
}
