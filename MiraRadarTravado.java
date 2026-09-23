package RoboGp9;

import robocode.AdvancedRobot;
import robocode.util.Utils;

/*
 Estrategia de mira que trava o radar e o canhao na direcao do inimigo
 mais proximo, usando o angulo relativo (bearing) para acompanhar o alvo
 mesmo durante movimentacao.
 */
public class MiraRadarTravado implements EstrategiaMira {

    @Override
    public void executar(AdvancedRobot robo, InfoInimigo inimigo) {

        double anguloAbsoluto = robo.getHeading() + inimigo.getBearing();
        double giroCanhao = Utils.normalRelativeAngleDegrees(anguloAbsoluto - robo.getGunHeading());
        double giroRadar = Utils.normalRelativeAngleDegrees(anguloAbsoluto - robo.getRadarHeading());
        robo.setTurnGunRight(giroCanhao);
        robo.setTurnRadarRight(giroRadar * 2);

        if (Math.abs(giroCanhao) < 5) {
            robo.setFire(1);
        }
    }
}