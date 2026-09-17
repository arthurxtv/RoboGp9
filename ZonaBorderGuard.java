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

    public boolean verificar(double x, double y) {
        if (tamanhoborda == 0) {
            tamanhoborda = 50;
        }

        Double limiteEsquerdo = tamanhoborda;
        Double limiteDireito = arena.larguraArena() - tamanhoborda;
        Double limiteCima = arena.alturaArena() - tamanhoborda;
        Double limiteBaixo = tamanhoborda;

        return (x < limiteEsquerdo || x > limiteDireito || y < limiteBaixo || y > limiteCima);
    }

    public boolean verificar(double x, double y, double margemExtra) {
        if (tamanhoborda == 0) {
            tamanhoborda = 50;
        }

        Double limiteEsquerdo = tamanhoborda + margemExtra;
        Double limiteDireito = arena.larguraArena() - tamanhoborda - margemExtra;
        Double limiteCima = arena.alturaArena() - tamanhoborda - margemExtra;
        Double limiteBaixo = tamanhoborda + margemExtra;

        return (x < limiteEsquerdo || x > limiteDireito || y < limiteBaixo || y > limiteCima);
    }

    public Point2D.Double posicaoSegura(double x, double y) {
        if (tamanhoborda == 0) {
            tamanhoborda = 50;
        }

        Double limiteEsquerdo = tamanhoborda;
        Double limiteDireito = arena.larguraArena() - tamanhoborda;
        Double limiteCima = arena.alturaArena() - tamanhoborda;
        Double limiteBaixo = tamanhoborda;

        Double posicaoXsegura = x;
        Double posicaoYsegura = y;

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

    public Point2D.Double posicaoSegura(double x, double y, double margemExtra) {
        if (tamanhoborda == 0) {
            tamanhoborda = 50;
        }

        Double limiteEsquerdo = tamanhoborda + margemExtra;
        Double limiteDireito = arena.larguraArena() - tamanhoborda - margemExtra;
        Double limiteCima = arena.alturaArena() - tamanhoborda - margemExtra;
        Double limiteBaixo = tamanhoborda + margemExtra;

        Double posicaoXsegura = x;
        Double posicaoYsegura = y;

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

    @Override
    public String toString() {
        return "ZonaBorderGuard [tamanhoborda=" + tamanhoborda + "]";
    }
}