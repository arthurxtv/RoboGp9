package RoboGp9;

import robocode.util.Utils;

public class EstadoAtacarAlisson implements Estado {
    private Contexto ctx;

    public EstadoAtacarAlisson(Contexto ctx) {
        this.ctx = ctx;
    }

    @Override
    public void executar() {
        MovimentoU.moverAte(ctx.robo, ctx.arena.centroArena().getX(), ctx.arena.centroArena().getY());
        InfoInimigo alisson = ctx.rastreador.getInimigo("lp2.alisson*");
        if (alisson != null) {
            double deltaX = alisson.getX() - ctx.robo.getX();
            double deltaY = alisson.getY() - ctx.robo.getY();
            double anguloAteAlvo = Math.toDegrees(Math.atan2(deltaX, deltaY));
            double anguloRelativo = Utils.normalRelativeAngleDegrees(anguloAteAlvo - ctx.robo.getGunHeading());
            ctx.robo.setTurnGunRight(anguloRelativo);
            ctx.robo.fire(1);
        }
    }

    @Override
    public Estado proximoEstado() {
        if (ctx.zona.verificar(ctx.robo.getX(), ctx.robo.getY(), 30)) {
            return new EstadoSairZonaProtegida(ctx, this);
        }
        return this;
    }
}