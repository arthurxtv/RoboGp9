package RoboGp9;

import robocode.util.Utils;
import java.awt.geom.Point2D;
import robocode.*;

public class RoboTeste extends AdvancedRobot {
	RoboGp9.Arena arena = new RoboGp9.Arena(this);
	RastreadorInimigo rInimigo = new RastreadorInimigo();
	ZonaBorderGuard zona; 

	EstrategiaMovimento estrategiaMovimento = new MovimentoOrbital();
	EstrategiaMira estrategiaMira = new MiraRadarTravado();

	public void run() {

		zona = new ZonaBorderGuard(this, arena, getSentryBorderSize());

		while (true) {
			setTurnRadarRight(360);
			boolean dentroDaZona = zona.verificar(getX(), getY(), 30);

			if (dentroDaZona) {
				Point2D.Double destino = zona.posicaoSegura(getX(), getY());
				double anguloAteDestino = Math.toDegrees(Math.atan2(destino.x - getX(), destino.y - getY()));
				double anguloRelativo = Utils.normalRelativeAngleDegrees(anguloAteDestino - getHeading());
				double distanciaAteDestino = Math.hypot(destino.x - getX(), destino.y - getY());

				setTurnRight(anguloRelativo);
				setAhead(distanciaAteDestino);
			} else {
				InfoInimigo alvo = rInimigo.getInimigoMaisProximo();
				if (alvo != null) {
					estrategiaMovimento.executar(this, alvo);
					estrategiaMira.executar(this, alvo);
				}
			}

			if (rInimigo.detectarRoboAlisson()) {
				InfoParede parede = arena.paredeMaisProxima();
				double anguloRelativo = Utils.normalRelativeAngleDegrees(parede.getAngulo() - getHeading());
				setTurnRight(anguloRelativo);
				setAhead(parede.getDistancia());
			}

			execute();
		}
	}

	public void onScannedRobot(ScannedRobotEvent e) {
		rInimigo.atualizar(e, this);
		fire(1);
	}

	public void onHitByBullet(HitByBulletEvent e) {
		back(10);
	}

	public void onHitWall(HitWallEvent e) {
		setBack(20);
	}
}