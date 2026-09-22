package RoboGp9;

public class EstadoReconhecimento implements Estado {
    private Contexto ctx;
    private EstrategiaMovimento estrategiaMovimento;
    private EstrategiaMira estrategiaMira;
    

    public EstadoReconhecimento(Contexto ctx, EstrategiaMovimento estrategiaMovimento, EstrategiaMira estrategiaMira) {
        this.ctx = ctx;
        this.estrategiaMovimento = estrategiaMovimento;
        this.estrategiaMira = estrategiaMira;
    }

    @Override
    public void executar() {
        InfoInimigo alvo = ctx.rastreador.getInimigoMaisProximo();
        if (alvo != null) {
            estrategiaMovimento.executar(ctx.robo, alvo);
            estrategiaMira.executar(ctx.robo, alvo);
        }
    }

    @Override
    public Estado proximoEstado() {
        if (ctx.zona.verificar(ctx.robo.getX(), ctx.robo.getY(), 30)) {
            return new EstadoSairZonaProtegida(ctx, this);
        }
        if (ctx.rastreador.detectarRoboAlisson()) {
            return new EstadoIrParaParede(ctx);
        }
        return this;
    }
}