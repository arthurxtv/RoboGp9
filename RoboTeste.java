 package RoboGp9;

import robocode.*;

public class RoboTeste extends AdvancedRobot {
	Arena arena;
	RastreadorInimigo rInimigo = new RastreadorInimigo();
	ZonaBorderGuard zona;
	GerenciadorEstados gerenciador;

	EstrategiaMovimento estrategiaMovimento = new MovimentoOrbital();
	EstrategiaMira estrategiaMira = new MiraRadarTravado();

	public void run() {
		arena = new Arena(this);
		double sentryBorderSize = getSentryBorderSize();
		zona = new ZonaBorderGuard(this, arena, sentryBorderSize);

		Contexto ctx = new Contexto(this, arena, zona, rInimigo, sentryBorderSize);
		Estado estadoInicial = new EstadoReconhecimento(ctx, estrategiaMovimento, estrategiaMira);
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
}