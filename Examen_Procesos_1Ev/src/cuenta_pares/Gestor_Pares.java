package cuenta_pares;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Gestor_Pares {
    private static final int numero = 8;

    static void main(String[] args) {

        List<Process> procesos = getProcesos(numero);

        List<String> resultados = new ArrayList<>();
        for (Process p : procesos) {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
                resultados.add(br.readLine());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        boolean resultadosOk = true;
        for (String s : resultados) {
            if (s == null) {
                resultadosOk = false;
                break;
            }
        }

        int resultadoTotal;
        if (resultadosOk) {
            resultadoTotal = 0;
            for (String s : resultados) {
                resultadoTotal += Integer.parseInt(s);
            }
        } else {
            resultadoTotal = -1;
        }

        System.out.println(resultadoTotal);
    }

    private static List<Process> getProcesos(int num) {
        // Número de entrada y rangos
        int numDividido = num / 3;
        int[] rango1 = {1, numDividido};
        int[] rango2 = {numDividido + 1, numDividido * 2};
        int[] rango3 = {numDividido * 2 + 1, num};

        ProcessBuilder pb1 = new ProcessBuilder("java", "-cp", "./out/production/Examen_Procesos_1Ev", "cuenta_pares.Contador_Pares", "" + rango1[0], "" + rango1[1]);
        ProcessBuilder pb2 = new ProcessBuilder("java", "-cp", "./out/production/Examen_Procesos_1Ev", "cuenta_pares.Contador_Pares", "" + rango2[0], "" + rango2[1]);
        ProcessBuilder pb3 = new ProcessBuilder("java", "-cp", "./out/production/Examen_Procesos_1Ev", "cuenta_pares.Contador_Pares", "" + rango3[0], "" + rango3[1]);

        List<Process> procesos;
        try {
            procesos = new ArrayList<>(List.of(pb1.start(), pb2.start(), pb3.start()));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return procesos;
    }

}
