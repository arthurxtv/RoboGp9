package RoboGp9;

import java.awt.geom.Point2D;
import robocode.*;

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
		zona = new ZonaBorderGuard(arena, sentryBorderSize);

		gerenciador = new GerenciadorEstados(new EstadoReconhecimento());

		while (true) {
			setTurnRadarRight(360);
			gerenciador.atualizar();
			execute();
		}
	}

	public void onScannedRobot(ScannedRobotEvent e) {
		rInimigo.atualizar(e, this);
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
		private double xParede;
		private double yParede;
		private boolean paredeDefinida = false;

		public void executar() {
			if (fase == PAREDE) {
				if (!paredeDefinida) {
					InfoParede parede = arena.paredeMaisProxima();
					double anguloRad = Math.toRadians(parede.getAngulo());
					xParede = getX() + Math.sin(anguloRad) * parede.getDistancia();
					yParede = getY() + Math.cos(anguloRad) * parede.getDistancia();
					paredeDefinida = true;
				}
				if (MovimentoU.moverAte(RoboTeste.this, xParede, yParede) < sentryBorderSize + 80) {
					fase = PATRULHA;
				}
			} else if (fase == PATRULHA) {
				double margemSegura = sentryBorderSize + 70;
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
				if (fugirDaZona()) {
					return;
				}
				MovimentoU.moverAte(RoboTeste.this, arena.centroArena().getX(), arena.centroArena().getY());
				InfoInimigo alisson = rInimigo.getInimigo("lp2.alisson*");

				if (alisson != null) {
					estrategiaMira.executar(RoboTeste.this, alisson);
				}
			}
		}

		public Estado proximoEstado() {
			return this;
		}
	}
}