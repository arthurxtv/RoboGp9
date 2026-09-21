package RoboGp9;

import robocode.util.Utils;
import java.awt.geom.Point2D;
import robocode.*;

public class RoboTeste extends AdvancedRobot {
	RoboGp9.Arena arena = new RoboGp9.Arena(this);
	RastreadorInimigo rInimigo = new RastreadorInimigo();
	ZonaBorderGuard zona;
	boolean indoPraParede = true;
	int quantidade = 0;

	EstrategiaMovimento estrategiaMovimento = new MovimentoOrbital();
	EstrategiaMira estrategiaMira = new MiraRadarTravado();

	TesteBatalhas registro = new TesteBatalhas();
	String nomeEstrategiaAtual = "MovimentoOrbital+MiraDoRadarTravada";

	public void run() {

		zona = new ZonaBorderGuard(this, arena, getSentryBorderSize());
		while (true) {
			setTurnRadarRight(360);
			boolean dentroDaZona = zona.verificar(getX(), getY(), 30);

			if (dentroDaZona) {
				Point2D.Double destino = zona.posicaoSegura(getX(), getY(), 30);
				moverAte(destino.x, destino.y);

			} else if (rInimigo.detectarRoboAlisson() && indoPraParede == true) {
				InfoParede parede = arena.paredeMaisProxima();
				double anguloRad = Math.toRadians(parede.getAngulo());
				double xParede = getX() + Math.sin(anguloRad) * parede.getDistancia();
				double yParede = getY() + Math.cos(anguloRad) * parede.getDistancia();
				boolean chegou = moverAte(xParede, yParede) < getSentryBorderSize() + 50;
				if (chegou == true) {
					indoPraParede = false;
				}
			} else if (rInimigo.detectarRoboAlisson() && !indoPraParede && quantidade < 4) {
				double margemSegura = getSentryBorderSize() + 30;
				double largura = arena.larguraArena();
				double cantox = margemSegura;
				double cantoy = margemSegura;

				if (quantidade % 3 > 0) {
					cantox = largura - margemSegura;
				}

				if (quantidade > 1) {
					cantoy = arena.alturaArena() - margemSegura;
				}

				if (moverAte(cantox, cantoy) < 25) {
					quantidade++;
				}
			} else if (rInimigo.detectarRoboAlisson() && !indoPraParede && quantidade > 3) {
				moverAte(arena.centroArena().getX(), arena.centroArena().getY());
				InfoInimigo detectouAlisson = rInimigo.getInimigo("lp2.alisson*");
				if (detectouAlisson != null) {
					double deltaX_ = detectouAlisson.getX() - getX();
					double deltaY_ = detectouAlisson.getY() - getY();
					double anguloAteDestino_ = Math.toDegrees(Math.atan2(deltaX_, deltaY_));
					double anguloRelativo_ = Utils.normalRelativeAngleDegrees(anguloAteDestino_ - getGunHeading());
					setTurnGunRight(anguloRelativo_);
					fire(1);
				}
			}

			// estrategias
			else {
				InfoInimigo alvo = rInimigo.getInimigoMaisProximo();
				if (alvo != null) {
					estrategiaMovimento.executar(this, alvo);
					estrategiaMira.executar(this, alvo);
				}
			}
			execute();
		}

	}

	private double moverAte(double destinoX, double destinoY) {
		double deltaX = destinoX - getX();
		double deltaY = destinoY - getY();
		double distancia = Math.hypot(deltaX, deltaY);
		double anguloAteDestino = Math.toDegrees(Math.atan2(deltaX, deltaY));
		double anguloRelativo = Utils.normalRelativeAngleDegrees(anguloAteDestino - getHeading());

		setTurnRight(anguloRelativo);
		setAhead(distancia);
		return distancia;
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

	public void onWin(WinEvent e) {
    registro.registrar(nomeEstrategiaAtual, true, getEnergy());
    registro.imprimirResumo(nomeEstrategiaAtual);
	}

	public void onDeath(DeathEvent e) {
		registro.registrar(nomeEstrategiaAtual, false, 0);
		registro.imprimirResumo(nomeEstrategiaAtual);
	}
}