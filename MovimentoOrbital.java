package RoboGp9;

import robocode.AdvancedRobot;

/*
 Estrategia de movimento orbital: mantem o robo circulando o inimigo a uma
 distancia aproximada de 150 pixels, dificultando a mira do adversario ao
 evitar movimento em linha reta.
 */

public class MovimentoOrbital implements EstrategiaMovimento {

    private static final double DISTANCIA_IDEAL = 150.0;

    @Override
    public void executar(AdvancedRobot robo, InfoInimigo inimigo) {
        double anguloPerpendicular = inimigo.getBearing() + 90;
        double diferenca = inimigo.getDistancia() - DISTANCIA_IDEAL;

        double anguloMovimento = anguloPerpendicular + (diferenca > 0 ? -20 : 20);

        robo.setTurnRight(anguloMovimento);
        robo.setAhead(100);
    }
}