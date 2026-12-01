package venta_entradas;

import java.util.Random;

public class Vendedor extends Thread {
    private String nombre;
    private Taquilla taquilla;
    private int entradasVendidas;

    public Vendedor(String nombre, Taquilla taquilla) {
        this.nombre = nombre;
        this.taquilla = taquilla;
        this.entradasVendidas = 0;
    }

    public int getEntradasVendidas() {
        return entradasVendidas;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public void run() {
        Random random = new Random();
        try {
            while (taquilla.getEntradasDisponibles() > 0) {
                taquilla.venderEntrada();
                entradasVendidas++;
                Thread.sleep(random.nextInt(300, 501));
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
