package RoboGp9;

import robocode.util.Utils;
import java.awt.geom.Point2D;
import java.lang.foreign.Arena;

import robocode.*;
//import java.awt.Color;

// API help : https://robocode.sourceforge.io/docs/robocode/robocode/Robot.html

/**
 * RoboTeste - a robot by (your name here)
 */
public class RoboTeste extends AdvancedRobot {
	RoboGp9.Arena arena = new RoboGp9.Arena(this);
	RastreadorInimigo rInimigo = new RastreadorInimigo();
	ZonaBorderGuard zona = new ZonaBorderGuard(this, arena, getSentryBorderSize());

	/**
	 * run: RoboTeste's default behavior
	 */
	public void run() {
		// Initialization of the robot should be put here

		// After trying out your robot, try uncommenting the import at the top,
		// and the next line:

		// setColors(Color.red,Color.blue,Color.green); // body,gun,radar

		// Robot main loop
		while (true) {
			setTurnRadarRight(360);
			boolean dentroDaZona = zona.verificar(getX(), getY(), 30); //aqui está passando a margem extra como parâmetro agora
			System.out.println("esta na zona do border guard? " + dentroDaZona);

			if (dentroDaZona) {
			Point2D.Double destino = zona.posicaoSegura(getX(), getY());
			double anguloAteDestino = Math.toDegrees(Math.atan2(destino.x - getX(), destino.y - getY()));
			double anguloRelativo = Utils.normalRelativeAngleDegrees(anguloAteDestino - getHeading());
			double distanciaAteDestino = Math.hypot(destino.x - getX(), destino.y - getY());

			setTurnRight(anguloRelativo);
			setAhead(distanciaAteDestino);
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

	/**
	 * onScannedRobot: What to do when you see another robot
	 */

	public void onScannedRobot(ScannedRobotEvent e) {
		rInimigo.atualizar(e, this);
		// System.out.println(rInimigo.toString());
		// System.out.println("achou? " + rInimigo.detectarRoboAlisson());
		// Replace the next line with any behavior you would like
		fire(1);
	}

	/**
	 * onHitByBullet: What to do when you're hit by a bullet
	 */
	public void onHitByBullet(HitByBulletEvent e) {
		// Replace the next line with any behavior you would like
		back(10);
	}

	/**
	 * onHitWall: What to do when you hit a wall
	 */
	public void onHitWall(HitWallEvent e) {
		// Replace the next line with any behavior you would like
		setBack(20);
	}
}
