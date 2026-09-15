package RoboGp9;

import java.awt.geom.Point2D;

public class Arena {
    RoboTeste roboTeste;

    public Arena(RoboTeste roboTeste) {
        this.roboTeste = roboTeste;
    }

    public Double alturaArena() {
        Double altura = roboTeste.getBattleFieldHeight();
        return altura;
    }

    public Double larguraArena() {
        Double largura = roboTeste.getBattleFieldWidth();
        return largura;
    }

    public Point2D centroArena() {
        Double centroX = larguraArena() / 2;
        Double centroY = alturaArena() / 2;
        Point2D.Double Centro = new Point2D.Double(centroX, centroY);
        return Centro;
    }

    public InfoParede paredeMaisProxima() {
        double x = roboTeste.getX();
        double y = roboTeste.getY();
        double direita = larguraArena() - x;
        double cima = alturaArena() - y;

        double horizontal = Math.min(x, direita);
        double vertical = Math.min(y, cima);

        double distanciaMinima = Math.min(horizontal, vertical);
        System.out.println(distanciaMinima);

        double angulo;
        if (distanciaMinima == x) {
            angulo = 270.00;
        } else if (distanciaMinima == direita) {
            angulo = 90.00;
        } else if (distanciaMinima == y) {
            angulo = 180.00;
        } else {
            angulo = 0.00;
        }

        return new InfoParede(angulo, distanciaMinima);
    }

    @Override
    public String toString() {
        return "Arena [largura=" + larguraArena() + "altura=" + alturaArena() + "]";
    }

}
