package RoboGp9;

import java.awt.geom.Point2D;

import robocode.AdvancedRobot;

//aqui foi feito a parte do código que cuida somente da arena do jogo, 
// contendo informações sobre ela como a sua altura, largura e centro

public class Arena {
    AdvancedRobot roboTeste;

    public Arena(AdvancedRobot roboTeste) {
        this.roboTeste = roboTeste;
    }

    public double alturaArena() {
        return roboTeste.getBattleFieldHeight();
    }

    public double larguraArena() {
        return roboTeste.getBattleFieldWidth();

    }

    public Point2D centroArena() {
        return new Point2D.Double(larguraArena() / 2, alturaArena() / 2);
    }

    // aqui foi feito esse método para justamente retornar a informação sobre
    // a parede mais proxima, para isso foram usadas variáveis para ajudar nessa
    // localização
    public InfoParede paredeMaisProxima() {
        double x = roboTeste.getX();
        double y = roboTeste.getY();
        double direita = larguraArena() - x;
        double cima = alturaArena() - y;

        double distanciaMinima = Math.min(Math.min(x, direita), Math.min(y, cima));

        // aqui foram feitos diversos testes para ir verificando se o a distancia
        // minima estava pra cima,baixo,direita ou esquerda
        double angulo = 0.00;

        // se a distancia for igual a x, quer dizer que estava pra esquerda
        // então o ângulo é 270
        if (distanciaMinima == x) {
            angulo = 270.00;
            // aqui se a distancia minima pra parede é a mesma que para a direita
            // se for o angulo é de 90 quer dizer que a parede mais proxima é a da direita

        } else if (distanciaMinima == direita) {
            angulo = 90.00;
            // se o angulo for de 180 a parede mais próxima é a de baixo

        } else if (distanciaMinima == y) {
            angulo = 180.00;
            // se não for nenhum dos casos é 0 graus que quer dizer para cima
        } else {
            angulo = 0.00;
        }
        System.out.println("x=" + x + " direita=" + direita + " y=" + y + " cima=" + cima + " min=" + distanciaMinima
                + " angulo=" + angulo);
        return new InfoParede(angulo, distanciaMinima);
    }
}
