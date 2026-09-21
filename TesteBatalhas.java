package RoboGp9;

public class TesteBatalhas {
    private int vitorias = 0;
    private int derrotas = 0;
    private double somaEnergia = 0;

    public void registrar(boolean vitoria, double energiaFinal) {
        if (vitoria) {
            vitorias++;
        } else {
            derrotas++;
        }
        somaEnergia += energiaFinal;
    }

    public void imprimirResumo() {
        int total = vitorias + derrotas;
        if (total == 0) return;
        System.out.println("V:" + vitorias + " D:" + derrotas + " EnergiaMedia:" + (somaEnergia / total));
    }
}