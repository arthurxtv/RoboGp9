package RoboGp9;

import robocode.AdvancedRobot;

public interface EstrategiaTiro {
    boolean deveAtirar(AdvancedRobot robo, InfoInimigo inimigo);
    double calcularPotencia(AdvancedRobot robo, InfoInimigo inimigo);
}