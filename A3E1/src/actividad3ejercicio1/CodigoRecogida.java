package actividad3ejercicio1;

import java.util.UUID;
public class CodigoRecogida {
    private String codigo;
    private Envio envioAsociado;
    public CodigoRecogida(Envio envio) {
        codigo = UUID.randomUUID().toString();
        envioAsociado = envio;
        envio.codigoRecogida = this;
    }
}
