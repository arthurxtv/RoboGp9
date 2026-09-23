package RoboGp9;

//aqui vão só ser pegos as informações dos inimigos rastreados pelo radar do robô
//como por exemplo nome, distancia, o bearing que seria o angulo relativo até o alvo
// o heading que é a direção para onde o robo aponta, fora isso também tem
//x, y
public class InfoInimigo {
    private double distancia;
    private double bearing;

    public InfoInimigo(double distancia, double bearing) {
        this.distancia = distancia;
        this.bearing = bearing;
    }

    public double getDistancia() {
        return distancia;
    }

    public double getBearing() {
        return bearing;
    }
}