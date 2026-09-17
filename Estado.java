package RoboGp9;

public interface Estado {
    void executar();
    Estado proximoEstado();
}