package RoboGp9;

public class EstadoPatrulharCantos implements Estado {
    private Contexto ctx;
    private int quantidade = 0;

    public EstadoPatrulharCantos(Contexto ctx) {
        this.ctx = ctx;
    }

    @Override
    public void executar() {
        double margemSegura = ctx.sentryBorderSize + 30;
        double largura = ctx.arena.larguraArena();
        double cantoX = margemSegura;
        double cantoY = margemSegura;

        if (quantidade % 3 > 0) {
            cantoX = largura - margemSegura;
        }
        if (quantidade > 1) {
            cantoY = ctx.arena.alturaArena() - margemSegura;
        }

        if (MovimentoU.moverAte(ctx.robo, cantoX, cantoY) < 25) {
            quantidade++;
        }
    }

    @Override
    public Estado proximoEstado() {
        if (ctx.zona.verificar(ctx.robo.getX(), ctx.robo.getY(), 30)) {
            return new EstadoSairZonaProtegida(ctx, this);
        }
        if (quantidade > 3) {
            return new EstadoAtacarAlisson(ctx);
        }
        return this;
    }
}