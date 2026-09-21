package RoboGp9;

import robocode.AdvancedRobot;

/*
 Estrategia de movimento lateral continuo: desloca o robo perpendicularmente
 ao inimigo, alternando a direcao periodicamente (a cada 40 ticks) para
 reduzir a previsibilidade do movimento e dificultar a mira do adversario.
 */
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