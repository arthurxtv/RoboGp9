package RoboGp9;

import robocode.AdvancedRobot;

public class MiraRadarTravado implements EstrategiaMira {

    @Override
    public void executar(AdvancedRobot robo, InfoInimigo inimigo) {
        double anguloAbsoluto = robo.getHeading() + inimigo.getBearing();
        double giroCanhao = normalizarAngulo(anguloAbsoluto - robo.getGunHeading());
        double giroRadar = normalizarAngulo(anguloAbsoluto - robo.getRadarHeading());

        robo.setTurnGunRight(giroCanhao);
        robo.setTurnRadarRight(giroRadar * 2);
    }

    private double normalizarAngulo(double angulo) {
        while (angulo > 180) angulo -= 360;
        while (angulo < -180) angulo += 360;
        return angulo;
    }
}