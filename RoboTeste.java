package RoboGp9;

import robocode.util.Utils;
import java.awt.geom.Point2D;
import robocode.*;

public class RoboTeste extends AdvancedRobot {
	RoboGp9.Arena arena = new RoboGp9.Arena(this);
	RastreadorInimigo rInimigo = new RastreadorInimigo();
	ZonaBorderGuard zona;
	int canto_atual = 0;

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
				double largura = arena.larguraArena();
				double altura = arena.alturaArena();
				InfoParede parede = arena.paredeMaisProxima();
				double anguloRelativo = Utils.normalRelativeAngleDegrees(parede.getAngulo() - getHeading());
				setTurnRight(anguloRelativo);
				setAhead(parede.getDistancia());
				Point2D.Double[] cantos = new Point2D.Double[] {
						new Point2D.Double(30, 30), // 30 é a margem
						new Point2D.Double(largura - 30, 30),
						new Point2D.Double(largura - 30, altura - 30),
						new Point2D.Double(30, altura - 30),
				};
				Point2D.Double destDouble = cantos[canto_atual];
				double deltaX = destDouble.x - getX();
				double deltaY = destDouble.y - getY();
				double distancia = Math.hypot(deltaX, deltaY);

				if (distancia < 25) { // o 25 é só de exemplo mesmo
					canto_atual = (canto_atual + 1) % 4;
				} else {
					double anguloAteDestino = Math.toDegrees(Math.atan2(deltaX, deltaY));
					double anguloRelativo_ = Utils.normalRelativeAngleDegrees(anguloAteDestino - getHeading());
					setTurnRight(anguloRelativo_);
					setAhead(distancia);
				}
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