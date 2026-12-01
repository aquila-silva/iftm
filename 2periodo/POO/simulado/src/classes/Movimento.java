package src.classes;


public class Movimento {
    private String data;
    private Conta conta;
    private String historico;
    private Float valor;
    private int operacao;
    private float saldoAnterior;

    private final static int sacar = 0;
    private final static int depositar = 1;

    public Movimento(String data, Conta conta, String historico, Float valor, int operacao){
        this.data = data;
        this.conta = conta;
        this.historico = historico;
        this.valor = valor;
        this.operacao = operacao;
    }

    public boolean movimentar(){
        saldoAnterior = conta.getSaldo();
        if(operacao == sacar){
            if(conta.movimentar(valor, operacao))
                return true;    
            else
                return false;
        }
        return false;
    }

    public boolean movimentar(Especial especial){
        saldoAnterior = conta.getSaldo();

        if(operacao == sacar){
            if(conta.movimentar(valor, operacao, especial))
                return true;
            else
                return false;
        }
        return false;
    }


}
