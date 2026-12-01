package src.classes;


public class Especial {
    private float limite;
    private int tempo;

    public Especial() {
        this(0.0f, 0);
    }

    public Especial(float limite, int tempo) {
        if (!Float.isFinite(limite) || limite < 0.0f) {
            throw new IllegalArgumentException("limite inválido");
        }
        if (tempo < 0) {
            throw new IllegalArgumentException("tempo inválido");
        }
        this.limite = limite;
        this.tempo = tempo;
    }

    public float getLimite() {
        return limite;
    }

    public int getTempo() {
        return tempo;
    }

    public float defineTaxacao(float saldo) {
        if (!Float.isFinite(saldo)) {
            throw new IllegalArgumentException("saldo inválido");
        }
        if (tempo < 12) {
            return 0.002f;
        }
        if (tempo <= 23) {
            return saldo <= 0.0f ? 0.02f : 0.015f;
        }
        return saldo <= 0.0f ? 0.015f : 0.01f;
    }
}
