package RoboGp9;

import robocode.AdvancedRobot;
import robocode.util.Utils;

public class MiraRadarTravado implements EstrategiaMira {

    @Override
    public void executar(AdvancedRobot robo, InfoInimigo inimigo) {
        double anguloAbsoluto = robo.getHeading() + inimigo.getBearing();
        double giroCanhao = Utils.normalRelativeAngleDegrees(anguloAbsoluto - robo.getGunHeading());
        double giroRadar = Utils.normalRelativeAngleDegrees(anguloAbsoluto - robo.getRadarHeading());

        robo.setTurnGunRight(giroCanhao);
        robo.setTurnRadarRight(giroRadar * 2);
    }
}