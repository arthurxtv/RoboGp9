package RoboGp9;

public class GerenciadorEstados {
    private Estado estadoAtual;

    public GerenciadorEstados(Estado estadoInicial) {
        this.estadoAtual = estadoInicial;
    }

    public void atualizar() {
        estadoAtual.executar();
        estadoAtual = estadoAtual.proximoEstado();
    }
}