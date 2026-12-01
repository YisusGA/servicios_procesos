package cuenta_pares;

import java.io.BufferedWriter;

public class Contador_Pares {
    static void main(String[] args) {
        int inicio = Integer.parseInt(args[0]);
        int fin = Integer.parseInt(args[1]);
        int contador = (fin / 2 - (inicio -1) / 2);

        System.out.println(contador);
        System.out.flush();
    }
}
