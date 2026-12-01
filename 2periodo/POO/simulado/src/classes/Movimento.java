package src.classes;


public class Movimento {
    private String data;
    private Conta conta;
    private String historico;
    private float valor;
    private int operacao;
    private float saldoAnterior;
    private float saldoPosterior;
    private boolean realizado;

    public Movimento(String data, Conta conta, String historico, float valor, int operacao){
        if (data == null || historico == null || conta == null) {
            throw new IllegalArgumentException("data, conta e histórico são obrigatórios");
        }
        this.data = data;
        this.conta = conta;
        this.historico = historico;
        this.valor = valor;
        this.operacao = operacao;
    }

    public boolean movimentar(){
        saldoAnterior = conta.getSaldo();
        realizado = conta.movimentar(valor, operacao);
        if (realizado) {
            saldoPosterior = conta.getSaldo();
        }
        return realizado;
    }

    public boolean movimentar(Especial especial){
        if (especial == null) {
            throw new IllegalArgumentException("conta especial não informada");
        }
        saldoAnterior = conta.getSaldo();
        realizado = conta.movimentar(valor, operacao, especial);
        if (realizado) {
            saldoPosterior = conta.getSaldo();
        }
        return realizado;
    }

    void estornar() {
        if (realizado) {
            conta.restaurarSaldo(saldoAnterior);
            realizado = false;
        }
    }

    public String getData() {
        return data;
    }

    public Conta getConta() {
        return conta;
    }

    public String getHistorico() {
        return historico;
    }

    public float getValor() {
        return valor;
    }

    public int getOperacao() {
        return operacao;
    }

    public float getSaldoAnterior() {
        return saldoAnterior;
    }

    public float getSaldoPosterior() {
        return saldoPosterior;
    }
}
