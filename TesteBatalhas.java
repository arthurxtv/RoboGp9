package RoboGp9;

import java.util.ArrayList;
import java.util.List;

public class TesteBatalhas {

    public static class Resultado {
        String estrategia;
        boolean vitoria;
        double energiaFinal;

        public Resultado(String estrategia, boolean vitoria, double energiaFinal) {
            this.estrategia = estrategia;
            this.vitoria = vitoria;
            this.energiaFinal = energiaFinal;
        }
    }

    private List<Resultado> resultados = new ArrayList<>();

    public void registrar(String estrategia, boolean vitoria, double energiaFinal) {
        resultados.add(new Resultado(estrategia, vitoria, energiaFinal));
    }

    public void imprimirResumo(String estrategia) {
        int vitorias = 0;
        double somaEnergia = 0;
        int total = 0;

        for (Resultado r : resultados) {
            if (r.estrategia.equals(estrategia)) {
                total++;
                if (r.vitoria) vitorias++;
                somaEnergia += r.energiaFinal;
            }
        }

        if (total == 0) {
            System.out.println("Nenhum resultado registrado para: " + estrategia);
            return;
        }

        System.out.println("Estrategia: " + estrategia);
        System.out.println("Batalhas: " + total);
        System.out.println("Vitorias: " + vitorias + " (" + (100.0 * vitorias / total) + "%)");
        System.out.println("Energia media final: " + (somaEnergia / total));
    }
}