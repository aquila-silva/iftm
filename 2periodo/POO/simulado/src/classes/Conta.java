package src.classes;


public class Conta {

    int numero;
    Cliente correntista;
    float saldo;

    public Conta(){}

    public Conta(int numero, Cliente correntista, float saldo){
        this.numero = numero;
        this.correntista = correntista;
        this.saldo = saldo;
    }

    public float getSaldo(){
        return saldo;
    }

    public void depositar(float valor){

        this.saldo += valor;

    }   

    public void depositar(float valor, Especial especial){

        this.saldo +=(valor - (valor * 0.005));
    }


    public void sacar(float saque){
        if(saque > saldo)
            throw new IllegalArgumentException("saldo insuficiente");
    }

    public void sacar(float saque, Especial especial){

        if(saque > saldo)
            throw new IllegalArgumentException("saldo insuficiente");
    } 
    
    public boolean movimentar(float valor, int operacao){

        if(operacao != 1 && operacao != 0)
            throw new IllegalArgumentException("operação inválida");

        try {
            sacar(valor);
            return true;
        } catch (Exception e) {
            System.out.println("erro: " + e.getMessage());
        }
        return false;
    }

    public boolean movimentar(float valor, int operacao, Especial especial){

        if(operacao != 1 && operacao != 0)
            throw new IllegalArgumentException("operação inválida");

        try {
            sacar(valor, especial);
            return true;
        } catch (Exception e) {
            System.out.println("erro: " + e.getMessage());
        }
        return false;
    }
}
