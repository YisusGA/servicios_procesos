package venta_entradas;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
        Taquilla taquilla = new Taquilla();
        List<Vendedor> vendedores = new ArrayList<>();

        for (int i = 0; i < 3; i++) {
            Vendedor v = new Vendedor("Vendedor" + (i + 1), taquilla);
            vendedores.add(v);
            v.start();
        }

        for (Vendedor v : vendedores) {
            try {
                v.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println("Entradas disponibles: " + taquilla.getEntradasDisponibles());

        for (Vendedor v : vendedores) {
            System.out.printf("%s ha vendido %d entradas\n", v.getNombre(), v.getEntradasVendidas());
        }
    }
}
