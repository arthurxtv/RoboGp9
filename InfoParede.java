package RoboGp9;

//informações da parede, como angulo e distancia de uma certa parede
public class InfoParede {
    private double angulo;
    private double distancia;

    public InfoParede(double angulo, double distancia) {
        this.angulo = angulo;
        this.distancia = distancia;
    }

    public double getAngulo() {
        return angulo;
    }

    public double getDistancia() {
        return distancia;
    }
    
}