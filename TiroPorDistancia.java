package RoboGp9;

import robocode.AdvancedRobot;

public class TiroPorDistancia implements EstrategiaTiro {

    @Override
    public boolean deveAtirar(AdvancedRobot robo, InfoInimigo inimigo) {
        return inimigo.getDistancia() < 400 && robo.getEnergy() > 15;
    }

    @Override
    public double calcularPotencia(AdvancedRobot robo, InfoInimigo inimigo) {
        if (inimigo.getDistancia() < 150) return 3.0;
        if (inimigo.getDistancia() < 300) return 2.0;
        return 1.0;
    }
}