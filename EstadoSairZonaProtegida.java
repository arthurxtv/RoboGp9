package RoboGp9;

import java.awt.geom.Point2D;

public class EstadoSairZonaProtegida implements Estado {
    private Contexto ctx;
    private Estado estadoAnterior;

    public EstadoSairZonaProtegida(Contexto ctx, Estado estadoAnterior) {
        this.ctx = ctx;
        this.estadoAnterior = estadoAnterior;
    }

    @Override
    public void executar() {
        Point2D.Double destino = ctx.zona.posicaoSegura(ctx.robo.getX(), ctx.robo.getY(), 30);
        MovimentoU.moverAte(ctx.robo, destino.x, destino.y);
    }

    @Override
    public Estado proximoEstado() {
        if (ctx.zona.verificar(ctx.robo.getX(), ctx.robo.getY(), 30)) {
            return this;
        }
        return estadoAnterior;
    }
}