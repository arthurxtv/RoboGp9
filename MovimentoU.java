package RoboGp9;

import robocode.AdvancedRobot;
import robocode.util.Utils;

public class MovimentoU {
    public static double moverAte(AdvancedRobot robo, double destinoX, double destinoY) {
        double deltaX = destinoX - robo.getX();
        double deltaY = destinoY - robo.getY();
        double distancia = Math.hypot(deltaX, deltaY);
        double anguloAteDestino = Math.toDegrees(Math.atan2(deltaX, deltaY));
        double anguloRelativo = Utils.normalRelativeAngleDegrees(anguloAteDestino - robo.getHeading());

        robo.setTurnRight(anguloRelativo);
        robo.setAhead(distancia);
        return distancia;
    }
}

//essa classe MovimentoU, é uma utilitária que tem o método moverAté.
//esse método calcula a distância e o quanto em graus o robo teria que virar
//para ficar de frente com seu alvo. Logo dps, ele move o robô nesse ângulo
//e retorna a distância entre eles. 