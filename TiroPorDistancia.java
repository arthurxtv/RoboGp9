package RoboGp9;

import robocode.AdvancedRobot;

/*
 Estrategia de tiro condicionada a distancia do inimigo e a energia do
 proprio robo. Evita disparos desperdicados em alvos distantes ou quando
 o robo esta com pouca energia, e ajusta a potencia do disparo conforme
 a proximidade do alvo (mais potencia de perto, onde a chance de acerto
 e maior).
 */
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