package RoboGp9;

import robocode.AdvancedRobot;

public class TiroFinal implements EstrategiaTiro {

    @Override
    public boolean deveAtirar(AdvancedRobot robo, InfoInimigo inimigo) {
        return inimigo.getDistancia() < 500;
    }

    @Override
    public double calcularPotencia(AdvancedRobot robo, InfoInimigo inimigo) {
        if (inimigo.getEnergia() < 20) return 3.0;
        if (inimigo.getDistancia() < 200) return 2.5;
        return 1.5;
    }
}