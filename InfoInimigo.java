package RoboGp9;

//aqui vão só ser pegos as informações dos inimigos rastreados pelo radar do robô
//como por exemplo nome, distancia, o bearing que seria o angulo relativo até o alvo
// o heading que é a direção para onde o robo aponta, fora isso também tem
//x, y
public class InfoInimigo {
    private double distancia;
    private double bearing;
    private double x;
    private double y;

    public InfoInimigo(double distancia, double bearing, double x,double y) {
        this.distancia = distancia;
        this.bearing = bearing;
        this.x = x;
        this.y = y;
    }

    public double getDistancia() {
        return distancia;
    }

    public double getBearing() {
        return bearing;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}