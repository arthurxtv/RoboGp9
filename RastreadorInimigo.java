package RoboGp9;

import java.util.HashMap;
import java.util.Map;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

public class RastreadorInimigo {
    private Map<String, InfoInimigo> inimigos = new HashMap<>();

    public void atualizar(ScannedRobotEvent e, AdvancedRobot meuRobot) {
        double x = meuRobot.getX();
        double y = meuRobot.getY();
        double distancia_inimigo = e.getDistance();
        double angulo = Math.toRadians(meuRobot.getHeading() + e.getBearing());
        double x_inimigo = x + Math.sin(angulo) * distancia_inimigo;
        double y_inimigo = y + Math.cos(angulo) * distancia_inimigo;

        InfoInimigo inimigo = new InfoInimigo(e.getName(), e.getDistance(), e.getBearing(), e.getEnergy(),
                e.getHeading(), x_inimigo, y_inimigo, e.getVelocity(), e.getTime());

        inimigos.put(inimigo.getNome(), inimigo);

    }

    @Override
    public String toString() {
        return "RastreadorInimigo [inimigos=" + inimigos + "]";
    }

    public InfoInimigo getInimigo(String nomeInimigo) {
        InfoInimigo infoInimigo = inimigos.get(nomeInimigo);
        if (infoInimigo == null) {
            return null;
        }
        return infoInimigo;
    }

    public InfoInimigo getInimigoMaisProximo() {
        InfoInimigo inimigoMaisProximo = null;
        for (InfoInimigo ini : inimigos.values()) {
            if (inimigoMaisProximo == null || ini.getDistancia() < inimigoMaisProximo.getDistancia()) {
                inimigoMaisProximo = ini;
            }
        }
        return inimigoMaisProximo;
    }

    public boolean detectarRoboAlisson(){
        if(getInimigo("lp2.alisson*") != null){
            return true;
        }
        else{
            return false;
        }
    }
}