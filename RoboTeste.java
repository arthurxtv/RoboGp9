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

	class EstadoReconhecimento implements Estado {
		@Override
		public void executar() {
			InfoInimigo alvo = rInimigo.getInimigoMaisProximo();
			if (alvo != null) {
				estrategiaMovimento.executar(RoboTeste.this, alvo);
				estrategiaMira.executar(RoboTeste.this, alvo);
			}
		}

		@Override
		public Estado proximoEstado() {
			if (zona.verificar(getX(), getY(), 30)) {
				return new EstadoSairZonaProtegida(this);
			}
			if (rInimigo.detectarRoboAlisson()) {
				return new EstadoIrParaParede();
			}
			return this;
		}
	}

	class EstadoSairZonaProtegida implements Estado {
		private Estado estadoAnterior;

		public EstadoSairZonaProtegida(Estado estadoAnterior) {
			this.estadoAnterior = estadoAnterior;
		}

		@Override
		public void executar() {
			Point2D.Double destino = zona.posicaoSegura(getX(), getY(), 30);
			MovimentoU.moverAte(RoboTeste.this, destino.x, destino.y);
		}

		@Override
		public Estado proximoEstado() {
			if (zona.verificar(getX(), getY(), 30)) {
				return this;
			}
			return estadoAnterior;
		}
	}

	class EstadoIrParaParede implements Estado {
		private double distanciaAteParede;

		@Override
		public void executar() {
			InfoParede parede = arena.paredeMaisProxima();
			double anguloRad = Math.toRadians(parede.getAngulo());
			double xParede = getX() + Math.sin(anguloRad) * parede.getDistancia();
			double yParede = getY() + Math.cos(anguloRad) * parede.getDistancia();
			distanciaAteParede = MovimentoU.moverAte(RoboTeste.this, xParede, yParede);
		}

		@Override
		public Estado proximoEstado() {
			if (zona.verificar(getX(), getY(), 30)) {
				return new EstadoSairZonaProtegida(this);
			}
			if (distanciaAteParede < sentryBorderSize + 50) {
				return new EstadoPatrulharCantos();
			}
			return this;
		}
	}

	class EstadoPatrulharCantos implements Estado {
		private int quantidade = 0;

		@Override
		public void executar() {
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
		}

		@Override
		public Estado proximoEstado() {
			if (zona.verificar(getX(), getY(), 30)) {
				return new EstadoSairZonaProtegida(this);
			}
			if (quantidade > 3) {
				return new EstadoAtacarAlisson();
			}
			return this;
		}
	}

	class EstadoAtacarAlisson implements Estado {
		@Override
		public void executar() {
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

		@Override
		public Estado proximoEstado() {
			if (zona.verificar(getX(), getY(), 30)) {
				return new EstadoSairZonaProtegida(this);
			}
			return this;
		}
	}
}