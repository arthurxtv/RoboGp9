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

    // método que verifica se o x e y do robo está na zona do border guard pegando
    // os 4 limites da arena(cima,baixo,esquerda e direita) e comparando se
    // em algum desses limites está sendo ultrapassado a borda
    public boolean verificar(double x, double y, double margemExtra) {
        double limiteEsquerdo = tamanhoborda + margemExtra;
        double limiteDireito = arena.larguraArena() - tamanhoborda - margemExtra;
        double limiteCima = arena.alturaArena() - tamanhoborda - margemExtra;
        double limiteBaixo = tamanhoborda + margemExtra;

        return (x < limiteEsquerdo || x > limiteDireito || y < limiteBaixo || y > limiteCima);
    }

    // Aqui é retornado uma localização x e y para o robo se locomover,
    // essa localização é a posição segura,
    // o robo entende que essa é a posição segura pois são feitas comparações
    // para ver qual limite que ele passou, e com isso a posição segura vira
    // o limite que ele passou
    public Point2D.Double posicaoSegura(double x, double y, double margemExtra) {
        double limiteEsquerdo = tamanhoborda + margemExtra;
        double limiteDireito = arena.larguraArena() - tamanhoborda - margemExtra;
        double limiteCima = arena.alturaArena() - tamanhoborda - margemExtra;
        double limiteBaixo = tamanhoborda + margemExtra;

        double posicaoXsegura = x;
        double posicaoYsegura = y;
        // nesse caso se o robo passar do limite esquerdo é atribuido que a
        // posição segura é a que ele passou
        if (x < limiteEsquerdo) {
            posicaoXsegura = limiteEsquerdo;
        } else if (x > limiteDireito) {
            posicaoXsegura = limiteDireito;
        }

        // aqui a lógica é a mesma, se ele passou do limite,
        // o limite era a posição segura
        if (y < limiteBaixo) {
            posicaoYsegura = limiteBaixo;
        } else if (y > limiteCima) {
            posicaoYsegura = limiteCima;
        }
        // e no final é retornado as coordenadas da posição que ele deve se mover
        return new Point2D.Double(posicaoXsegura, posicaoYsegura);
    }
}