package RoboGp9;

import robocode.AdvancedRobot;
import robocode.util.Utils;

public class MovimentoProximoParede implements EstrategiaMovimento {

    private Arena arena;

    public MovimentoProximoParede(Arena arena) {
        this.arena = arena;
    }

    @Override
    public void executar(AdvancedRobot robo, InfoInimigo inimigo) {
        InfoParede parede = arena.paredeMaisProxima();
        double anguloRelativo = Utils.normalRelativeAngleDegrees(parede.getAngulo() - robo.getHeading());
        robo.setTurnRight(anguloRelativo);
        robo.setAhead(Math.min(parede.getDistancia(), 80));
    }
}