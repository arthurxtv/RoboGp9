package RoboGp9;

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

    public double posicaoSegura(double x, double y) {
        if (tamanhoborda == 0) {
            tamanhoborda = 50;
        }

        Double limiteEsquerdo = tamanhoborda;
        Double limiteDireito = arena.larguraArena() - tamanhoborda;
        Double limiteCima = arena.alturaArena() - tamanhoborda;
        Double limiteBaixo = tamanhoborda;
    }
}
