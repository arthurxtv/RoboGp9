package RoboGp9;

public class InfoInimigo {
    private String nome;
    private Double distancia;
    private Double bearing;
    private Double energia;
    private Double hearing;
    private Double x;
    private Double y;
    private Double velocidade;
    private Long tempo;

    public InfoInimigo(String nome, Double distancia, Double bearing, Double energia, Double hearing, Double x,
            Double y, Double velocidade, Long tempo) {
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

    public Double getDistancia() {
        return distancia;
    }

    public void setDistancia(Double distancia) {
        this.distancia = distancia;
    }

    public Double getBearing() {
        return bearing;
    }

    public void setBearing(Double bearing) {
        this.bearing = bearing;
    }

    public Double getEnergia() {
        return energia;
    }

    public void setEnergia(Double energia) {
        this.energia = energia;
    }

    public Double getHearing() {
        return hearing;
    }

    public void setHearing(Double hearing) {
        this.hearing = hearing;
    }

    public Double getX() {
        return x;
    }

    public void setX(Double x) {
        this.x = x;
    }

    public Double getY() {
        return y;
    }

    public void setY(Double y) {
        this.y = y;
    }

    public Double getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(Double velocidade) {
        this.velocidade = velocidade;
    }

    public Long getTempo() {
        return tempo;
    }

    public void setTempo(Long tempo) {
        this.tempo = tempo;
    }

    @Override
    public String toString() {
        return "InfoInimigo [nome=" + nome + ", distancia=" + distancia + ", bearing=" + bearing + ", energia="
                + energia + ", hearing=" + hearing + ", x=" + x + ", y=" + y + ", velocidade=" + velocidade + ", tempo="
                + tempo + "]";
    }

}
