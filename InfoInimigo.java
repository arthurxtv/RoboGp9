package RoboGp9;

//aqui vão só ser pegos as informações dos inimigos rastreados pelo radar do robô
//como por exemplo nome, distancia, o bearing que seria o angulo relativo até o alvo
// o heading que é a direção para onde o robo aponta, fora isso também tem
// energia, x, y, velocidade e tempo
public class InfoInimigo {
    private String nome;
    private double distancia;
    private double bearing;
    private double energia;
    private double hearing;
    private double x;
    private double y;
    private double velocidade;
    private long tempo;

    public InfoInimigo(String nome, double distancia, double bearing, double energia, double hearing, double x,
            double y, double velocidade, long tempo) {
        this.nome = nome;
        this.distancia = distancia;
        this.bearing = bearing;
        this.energia = energia;
        this.hearing = hearing;
        this.x = x;
        this.y = y;
        this.velocidade = velocidade;
        this.tempo = tempo;
    }

    public String getNome() {
        return nome;
    }

    public double getDistancia() {
        return distancia;
    }

    public double getBearing() {
        return bearing;
    }

    public double getEnergia() {
        return energia;
    }

    public double getHearing() {
        return hearing;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getVelocidade() {
        return velocidade;
    }

    public long getTempo() {
        return tempo;
    }
}