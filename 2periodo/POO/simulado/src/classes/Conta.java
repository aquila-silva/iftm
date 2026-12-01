package src.classes;


public class Conta {

    public static final int SACAR = 0;
    public static final int DEPOSITAR = 1;

    private int numero;
    private Cliente correntista;
    private float saldo;

    public Conta(){}

    public Conta(int numero, Cliente correntista, float saldo){
        this.numero = numero;
        this.correntista = correntista;
        this.saldo = saldo;
    }

    public float getSaldo(){
        return saldo;
    }

    public int getNumero() {
        return numero;
    }

    public Cliente getCorrentista() {
        return correntista;
    }

    void restaurarSaldo(float saldoAnterior) {
        this.saldo = saldoAnterior;
    }

    public void depositar(float valor){
        validarValor(valor);
        this.saldo += valor;
    }   

    public void depositar(float valor, Especial especial){
        validarValor(valor);
        if (especial == null) {
            throw new IllegalArgumentException("conta especial não informada");
        }
        float taxa = especial.defineTaxacao(saldo);
        this.saldo += valor - (valor * taxa);
    }


    public void sacar(float saque) throws Restricao {
        validarValor(saque);
        if (saque > saldo) {
            throw new Restricao();
        }
        saldo -= saque;
    }

    public void sacar(float saque, Especial especial) throws Restricao {
        validarValor(saque);
        if (especial == null) {
            throw new IllegalArgumentException("conta especial não informada");
        }
        if (saque > saldo + especial.getLimite()) {
            throw new Restricao("saldo insuficiente, limite especial excedido");
        }
        saldo -= saque;
    } 
    
    public boolean movimentar(float valor, int operacao){

        validarOperacao(operacao);
        validarValor(valor);
        if (operacao == DEPOSITAR) {
            depositar(valor);
            return true;
        }
        try {
            sacar(valor);
            return true;
        } catch (Restricao e) {
            System.out.println("erro: " + e.getMessage());
            return false;
        }
    }

    public boolean movimentar(float valor, int operacao, Especial especial){
        validarOperacao(operacao);
        validarValor(valor);
        if (especial == null) {
            throw new IllegalArgumentException("conta especial não informada");
        }
        if (operacao == DEPOSITAR) {
            depositar(valor, especial);
            return true;
        }
        try {
            sacar(valor, especial);
            return true;
        } catch (Restricao e) {
            System.out.println("erro: " + e.getMessage());
            return false;
        }
    }

    private static void validarOperacao(int operacao) {
        if (operacao != DEPOSITAR && operacao != SACAR) {
            throw new IllegalArgumentException("operação inválida");
        }
    }

    private static void validarValor(float valor) {
        if (!Float.isFinite(valor) || valor <= 0.0f) {
            throw new IllegalArgumentException("valor deve ser positivo e finito");
        }
    }
}
