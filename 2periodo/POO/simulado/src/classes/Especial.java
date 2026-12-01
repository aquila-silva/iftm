package src.classes;


public class Especial {
    private float limite;
    private int tempo;

    public Especial(){}

    public Especial(float limite, int tempo){
        this.limite = limite;
        this.tempo = tempo;
    }

    public float defineTaxacao(float saldo){

        if(tempo < 12)
            return 0.002f;
        else if(tempo >= 12 && tempo <= 23 && saldo <= 0)
            return 0.02f;
        else if(tempo >= 12 && tempo <= 23 && saldo > 0)
            return 0.015f;
        else if(tempo >= 23 && saldo <= 0 )
            return 0.015f;
        else if(tempo >23 && saldo > 0)
            return 0.01f;
        else
            throw new IllegalArgumentException("não foi possível definir a taxa");
    }  
    
    
}
