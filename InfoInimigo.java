package RoboGp9;

public class InfoInimigo {
    private String nome;
    private double distancia;
    private double bearing;
    private double energia;
    private double hearing;
    private double x;
    private double y;
    private double velocidade;
    private Long tempo;

    public InfoInimigo(String nome, double distancia, double bearing, double energia, double hearing, double x,
            double y, double velocidade, Long tempo) {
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

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public double getBearing() {
        return bearing;
    }

    public void setBearing(double bearing) {
        this.bearing = bearing;
    }

    public double getEnergia() {
        return energia;
    }

    public void setEnergia(double energia) {
        this.energia = energia;
    }

    public double getHearing() {
        return hearing;
    }

    public void setHearing(double hearing) {
        this.hearing = hearing;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(double velocidade) {
        this.velocidade = velocidade;
    }

    public Long getTempo() {
        return tempo;
    }

    public void setTempo(Long tempo) {
        this.tempo = tempo;
    }
}