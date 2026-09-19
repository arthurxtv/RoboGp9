package RoboGp9;

import java.awt.geom.Point2D;

public class ZonaBorderGuard {
    private RoboTeste roboTeste;
    private Arena arena;
    private double tamanhoborda;

    public ZonaBorderGuard(RoboTeste roboTeste, Arena arena, double tamanhoborda) {
        this.roboTeste = roboTeste;
        this.arena = arena;
        this.tamanhoborda = tamanhoborda;
    }

    public boolean verificar(double x, double y, double margemExtra) {
        double limiteEsquerdo = tamanhoborda + margemExtra;
        double limiteDireito = arena.larguraArena() - tamanhoborda - margemExtra;
        double limiteCima = arena.alturaArena() - tamanhoborda - margemExtra;
        double limiteBaixo = tamanhoborda + margemExtra;

        return (x < limiteEsquerdo || x > limiteDireito || y < limiteBaixo || y > limiteCima);
    }

    public Point2D.Double posicaoSegura(double x, double y, double margemExtra) {
        double limiteEsquerdo = tamanhoborda + margemExtra;
        double limiteDireito = arena.larguraArena() - tamanhoborda - margemExtra;
        double limiteCima = arena.alturaArena() - tamanhoborda - margemExtra;
        double limiteBaixo = tamanhoborda + margemExtra;

        double posicaoXsegura = x;
        double posicaoYsegura = y;

        if (x < limiteEsquerdo) {
            posicaoXsegura = limiteEsquerdo;
        } else if (x > limiteDireito) {
            posicaoXsegura = limiteDireito;
        }

        if (y < limiteBaixo) {
            posicaoYsegura = limiteBaixo;
        } else if (y > limiteCima) {
            posicaoYsegura = limiteCima;
        }

        return new Point2D.Double(posicaoXsegura, posicaoYsegura);
    }
}