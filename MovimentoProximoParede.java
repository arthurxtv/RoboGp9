package RoboGp9;

import robocode.AdvancedRobot;
import robocode.util.Utils;

/*
 Estrategia de movimento que mantem o robo proximo a parede mais proxima,
 reduzindo os angulos de ataque disponiveis para o adversario e limitando
 a exposicao do robo no centro da arena.
 */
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