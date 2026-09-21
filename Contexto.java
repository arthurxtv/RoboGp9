package RoboGp9;

import robocode.AdvancedRobot;

public class Contexto {
    public AdvancedRobot robo;
    public Arena arena;
    public ZonaBorderGuard zona;
    public RastreadorInimigo rastreador;
    public double sentryBorderSize;

    public Contexto(AdvancedRobot robo, Arena arena, ZonaBorderGuard zona, RastreadorInimigo rastreador,
            double sentryBorderSize) {
        this.robo = robo;
        this.arena = arena;
        this.zona = zona;
        this.rastreador = rastreador;
        this.sentryBorderSize = sentryBorderSize;
    }
}

/**
 * padrão de projeto Context Object.
 *
 * ele reúne informações que as classes compartilham nessa classe de contexto.
 * Assim, não precisa ficar inserindo elas no construtor de cada classe,
 * apenas criar/chamar o objeto e acessar os valores.
 *
 * Na máquina de estados do robo, o Contexto carrega robô, arena, zona protegida,
 * rastreador de inimigos e o tamanho da borda do Sentry. Uma única
 * instância é feita quando iniciamos a partida (RoboTeste.run()) e é repassada de
 * estado em estado a cada transição, o que faz que todos enxerguem os
 * mesmos objetos compartilhados (arena, zona, rastreador) sem duplicar.

 */