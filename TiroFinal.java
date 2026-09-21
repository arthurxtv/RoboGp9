package RoboGp9;

import robocode.AdvancedRobot;

/*
 Estrategia de tiro finalizador: aumenta a potencia do disparo quando o
 inimigo esta com pouca energia (abaixo de 20), funcionando como um "tiro
 de remate" para acelerar a eliminacao de adversarios ja enfraquecidos.
 */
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