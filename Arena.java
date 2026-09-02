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

    public Double paredeMaisProxima() {
        Double x = roboTeste.getX();
        Double y = roboTeste.getY();
        Double direita = larguraArena() - x;
        Double cima = alturaArena() - y;

        Double horizontal = Math.min(x, direita);
        Double vertical = Math.min(y, cima);

        return Math.min(horizontal, vertical);
    }
}
