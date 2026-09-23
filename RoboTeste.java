package RoboGp9;

import java.awt.geom.Point2D;
import robocode.*;
import robocode.util.Utils;

public class RoboTeste extends AdvancedRobot {
	Arena arena;
	RastreadorInimigo rInimigo = new RastreadorInimigo();
	ZonaBorderGuard zona;
	GerenciadorEstados gerenciador;
	double sentryBorderSize;

	EstrategiaMovimento estrategiaMovimento = new MovimentoOrbital();
	EstrategiaMira estrategiaMira = new MiraRadarTravado();

	public void run() {
		arena = new Arena(this);
		sentryBorderSize = getSentryBorderSize();
		zona = new ZonaBorderGuard(this, arena, sentryBorderSize);

		Estado estadoInicial = new EstadoReconhecimento();
		gerenciador = new GerenciadorEstados(estadoInicial);

		while (true) {
			setTurnRadarRight(360);
			gerenciador.atualizar();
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

	private boolean fugirDaZona() {
		if (!zona.verificar(getX(), getY(), 30)) {
			return false;
		}
		Point2D.Double destino = zona.posicaoSegura(getX(), getY(), 30);
		MovimentoU.moverAte(this, destino.x, destino.y);
		return true;
	}

	class EstadoReconhecimento implements Estado {
		@Override
		public void executar() {
			if (fugirDaZona()) {
				return;
			}
			InfoInimigo alvo = rInimigo.getInimigoMaisProximo();
			if (alvo != null) {
				estrategiaMovimento.executar(RoboTeste.this, alvo);
				estrategiaMira.executar(RoboTeste.this, alvo);
			}
		}

		@Override
		public Estado proximoEstado() {
			if (rInimigo.detectarRoboAlisson()) {
				return new EstadoEtapa1();
			}
			return this;
		}
	}

	class EstadoEtapa1 implements Estado {
		private static final int PAREDE = 0;
		private static final int PATRULHA = 1;
		private static final int ATAQUE = 2;
		private int fase = PAREDE;
		private int quantidade = 0;

		@Override
		public void executar() {
			if (fugirDaZona()) {
				return;
			}
			if (fase == PAREDE) {
				InfoParede parede = arena.paredeMaisProxima();
				double anguloRad = Math.toRadians(parede.getAngulo());
				double xParede = getX() + Math.sin(anguloRad) * parede.getDistancia();
				double yParede = getY() + Math.cos(anguloRad) * parede.getDistancia();
				if (MovimentoU.moverAte(RoboTeste.this, xParede, yParede) < sentryBorderSize + 50) {
					fase = PATRULHA;
				}
			} else if (fase == PATRULHA) {
				double margemSegura = sentryBorderSize + 30;
				double largura = arena.larguraArena();
				double cantoX = margemSegura;
				double cantoY = margemSegura;

				if (quantidade % 3 > 0) {
					cantoX = largura - margemSegura;
				}
				if (quantidade > 1) {
					cantoY = arena.alturaArena() - margemSegura;
				}

				if (MovimentoU.moverAte(RoboTeste.this, cantoX, cantoY) < 25) {
					quantidade++;
				}
				if (quantidade > 3) {
					fase = ATAQUE;
				}
			} else {
				MovimentoU.moverAte(RoboTeste.this, arena.centroArena().getX(), arena.centroArena().getY());
				InfoInimigo alisson = rInimigo.getInimigo("lp2.alisson*");
				if (alisson != null) {
					double deltaX = alisson.getX() - getX();
					double deltaY = alisson.getY() - getY();
					double anguloAteAlvo = Math.toDegrees(Math.atan2(deltaX, deltaY));
					double anguloRelativo = Utils.normalRelativeAngleDegrees(anguloAteAlvo - getGunHeading());
					setTurnGunRight(anguloRelativo);
					fire(1);
				}
			}
		}

		@Override
		public Estado proximoEstado() {
			return this;
		}
	}
}