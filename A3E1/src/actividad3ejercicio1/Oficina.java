package actividad3ejercicio1;

public class Oficina {
    private String codigo;
    private int totalEstanterias = 5;
    private Estanteria[] estanterias = new Estanteria[5];
    public Oficina(String codigo) {
        this.codigo = codigo;
        for (int i = 0; i < totalEstanterias; i++) {
            estanterias[i] = new Estanteria(i + 1);
            estanterias[i].oficinaAsociada = this;
            if (i > 0) estanterias[i - 1].estanteriaSiguiente = estanterias[i];
        }
    }
    public int getTotalEstanterias() { return totalEstanterias; }
    public int rotarPaquetes() {
        int movidos = 0;
        int total = getTotalEstanterias();
        for (int i = 0; i < total; i++) {
            int movidosEstanteria = estanterias[i].rotarPaquetes();
            movidos += movidosEstanteria;
        }
        return movidos;
    }
}
