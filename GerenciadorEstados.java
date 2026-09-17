package RoboGp9;

public class GerenciadorEstados {
    private Estado estadoAtual;

    public GerenciadorEstados(Estado estadoInicial) {
        this.estadoAtual = estadoInicial;
    }

    public void atualizar() {
        estadoAtual.executar();
        Estado proximo = estadoAtual.proximoEstado();
        if (proximo != null && proximo != estadoAtual) {
            estadoAtual = proximo;
        }
    }

    public Estado getEstadoAtual() {
        return estadoAtual;
    }
}