package RoboGp9;

import java.util.HashMap;
import java.util.Map;
import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;

//a classe para rastrear o inimigo basicamente devolve informações sobre o inimigo
// e também detecta qual inimigo está mais próxima, também retorna se detectou o robo alisson
public class RastreadorInimigo {
    private Map<String, InfoInimigo> inimigos = new HashMap<>();

    public void atualizar(ScannedRobotEvent e, AdvancedRobot meuRobot) {
        // aqui nesse método foi decidido usar hashMap por causa da sua facilidade de
        // gerenciamento
        // principalmente porque com ele se evita duplicar o mesmo robo, nesses casos o
        // robo antigo é substituido pelo novo,
        // com isso a cada robô que ia sendo scaneado ele ia sendo acrescentado no
        // hashmap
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

    public InfoInimigo getInimigo(String nomeInimigo) {
        return inimigos.get(nomeInimigo);
    }

    // método para pegar o inimigo mais proximo percorrendo os valores do hashMap
    // e comparando qual é a menor distância, no primeiro caso desse if
    // é comparado se o inimigoMaisProximo é null, que em um primeiro caso vai ser,
    // mas depois nas outras iterações não vai mais ser, e aí vai entrar a segunda
    // comparação
    public InfoInimigo getInimigoMaisProximo() {
        InfoInimigo inimigoMaisProximo = null;
        for (InfoInimigo ini : inimigos.values()) {
            if (inimigoMaisProximo == null || ini.getDistancia() < inimigoMaisProximo.getDistancia()) {
                inimigoMaisProximo = ini;
            }
        }
        return inimigoMaisProximo;
    }

    public boolean detectarRoboAlisson() {
        if (getInimigo("lp2.alisson*") != null) {
            return true;
        } else {
            return false;
        }
    }
}