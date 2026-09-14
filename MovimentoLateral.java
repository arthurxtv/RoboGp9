package RoboGp9;

import robocode.AdvancedRobot;

public class MovimentoLateral implements EstrategiaMovimento {

    private int direcao = 1;

    @Override
    public void executar(AdvancedRobot robo, InfoInimigo inimigo) {
        robo.setTurnRight(inimigo.getBearing() + 90 * direcao);
        robo.setAhead(150 * direcao);

        // Inverte a direção periodicamente para não ficar previsível
        if (inimigo.getTempo() % 40 == 0) {
            direcao *= -1;
        }
    }
}