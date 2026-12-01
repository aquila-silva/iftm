package src.classes;


public class Restricao extends Exception {

    private static final long serialVersionUID = 1L;

    public Restricao() {
        this("saldo insuficiente");
    }

    public Restricao(String mensagem) {
        super(mensagem);
    }
}
