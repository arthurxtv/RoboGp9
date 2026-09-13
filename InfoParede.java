package RoboGp9;

public class InfoParede {
    private Double angulo;
    private Double distancia;

    public InfoParede(Double angulo, Double distancia) {
        this.angulo = angulo;
        this.distancia = distancia;
    }

    public Double getAngulo() {
        return angulo;
    }

    public Double getDistancia() {
        return distancia;
    }

    @Override
    public String toString() {
        return "InfoParede[ angulo = " +angulo + "distancia = " + distancia + "]";
    }
}