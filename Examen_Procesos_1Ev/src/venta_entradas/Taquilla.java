package venta_entradas;

public class Taquilla {
    private int entradasDisponibles;
    private final Object lock;

    public Taquilla() {
        this.lock = new Object();
        this.entradasDisponibles = 20;
    }

    public void venderEntrada() {
        synchronized (lock) {
            entradasDisponibles--;
            if (entradasDisponibles < 0) {
                entradasDisponibles = 0;
            }
        }
    }

    public int getEntradasDisponibles() {
        return entradasDisponibles;
    }
}
