package RoboGp9;

public class EstadoIrParaParede implements Estado {
    private Contexto ctx;
    private double distanciaAteParede;

    public EstadoIrParaParede(Contexto ctx) {
        this.ctx = ctx;
    }

    @Override
    public void executar() {
        InfoParede parede = ctx.arena.paredeMaisProxima();
        double anguloRad = Math.toRadians(parede.getAngulo());
        double xParede = ctx.robo.getX() + Math.sin(anguloRad) * parede.getDistancia();
        double yParede = ctx.robo.getY() + Math.cos(anguloRad) * parede.getDistancia();
        distanciaAteParede = MovimentoU.moverAte(ctx.robo, xParede, yParede);
    }

    @Override
    public Estado proximoEstado() {
        if (ctx.zona.verificar(ctx.robo.getX(), ctx.robo.getY(), 30)) {
            return new EstadoSairZonaProtegida(ctx, this);
        }
        if (distanciaAteParede < ctx.sentryBorderSize + 50) {
            return new EstadoPatrulharCantos(ctx);
        }
        return this;
    }
}