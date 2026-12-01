package src.classes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Transacao {

    private List<Movimento> movimentos;

    public Transacao() {
        movimentos = new ArrayList<>();
    }

    public boolean realizarTransacao(String data, Conta conta, String historico, float valor, int operacao) {

        Movimento movimento = new Movimento(data, conta, historico, valor, operacao);
        if (movimento.movimentar()) {
            movimentos.add(movimento);
            return true;
        }
        return false;
    }

    public boolean realizarTransacao(String data, Conta conta, Especial especial, String historico, float valor, int operacao) {
        if (especial == null) {
            throw new IllegalArgumentException("conta especial não informada");
        }
        Movimento movimento = new Movimento(data, conta, historico, valor, operacao);
        if (movimento.movimentar(especial)) {
            movimentos.add(movimento);
            return true;
        }
        return false;
    }

    public void estornarTransacao() {
        for (int i = movimentos.size() - 1; i >= 0; i--) {
            Movimento movimento = movimentos.get(i);
            if (movimento != null) {
                movimento.estornar();
            }
            movimentos.set(i, null);
        }
    }

    public List<Movimento> getMovimentos() {
        return Collections.unmodifiableList(new ArrayList<>(movimentos));
    }
}
