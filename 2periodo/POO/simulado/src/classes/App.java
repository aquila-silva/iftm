package src.classes;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class App{

    public static void main(String[] args) {
        Transacao transacao = new Transacao();
        Cliente cliente = new Cliente("Ana Silva", "000.000.000-00");
        Conta conta = new Conta(1, cliente, 1000.0f);
        int tipo = 1;
        float saldoAnterior = conta.getSaldo();

        if (tipo == 1) {
            transacao.realizarTransacao("01/11/2023", conta, "Depósito em dinheiro", 300.0f, Conta.DEPOSITAR);
            transacao.realizarTransacao("03/11/2023", conta, "Compra no débito - mercado", 86.45f, Conta.SACAR);
            transacao.realizarTransacao("05/11/2023", conta, "Transferência recebida", 450.0f, Conta.DEPOSITAR);
            transacao.realizarTransacao("08/11/2023", conta, "Pagamento de conta de energia", 142.70f, Conta.SACAR);
            transacao.realizarTransacao("10/11/2023", conta, "Saque em caixa eletrônico", 100.0f, Conta.SACAR);
            transacao.realizarTransacao("15/11/2023", conta, "Depósito de salário", 2200.0f, Conta.DEPOSITAR);
            transacao.realizarTransacao("18/11/2023", conta, "Compra no débito - farmácia", 64.90f, Conta.SACAR);
            transacao.realizarTransacao("20/11/2023", conta, "Pagamento de internet", 119.99f, Conta.SACAR);
        } else if (tipo == 2) {
            Especial especial = new Especial(500.0f, 12);
            transacao.realizarTransacao("01/11/2023", conta, especial, "Depósito em dinheiro", 300.0f, Conta.DEPOSITAR);
            transacao.realizarTransacao("03/11/2023", conta, especial, "Compra no débito - mercado", 86.45f, Conta.SACAR);
            transacao.realizarTransacao("05/11/2023", conta, especial, "Transferência recebida", 450.0f, Conta.DEPOSITAR);
            transacao.realizarTransacao("08/11/2023", conta, especial, "Pagamento de conta de energia", 142.70f, Conta.SACAR);
            transacao.realizarTransacao("10/11/2023", conta, especial, "Saque em caixa eletrônico", 100.0f, Conta.SACAR);
            transacao.realizarTransacao("15/11/2023", conta, especial, "Depósito de salário", 2200.0f, Conta.DEPOSITAR);
            transacao.realizarTransacao("18/11/2023", conta, especial, "Compra no débito - farmácia", 64.90f, Conta.SACAR);
            transacao.realizarTransacao("20/11/2023", conta, especial, "Pagamento de internet", 119.99f, Conta.SACAR);
        } else {
            throw new IllegalArgumentException("tipo de conta inválido");
        }

        Map<String, String> usuariosAutorizados = new HashMap<>();
        usuariosAutorizados.put("admin", "Admin@123");
        Validacao validacao = new Validacao(usuariosAutorizados);
        Scanner scanner = new Scanner(System.in);

        if (!autorizarRelatorio(scanner, validacao)) {
            return;
        }

        imprimirExtrato(conta, transacao, saldoAnterior);
    }

    private static void imprimirExtrato(Conta conta, Transacao transacao, float saldoAnterior) {
        System.out.println();
        System.out.println("========================================");
        System.out.println("             EXTRATO BANCÁRIO");
        System.out.println("Conta: " + conta.getNumero());
        System.out.println("Correntista: " + conta.getCorrentista().getNome());
        System.out.println("========================================");
        System.out.println();
        System.out.println("SALDO ANTERIOR");
        System.out.println("R$ " + formatarMoeda(saldoAnterior));

        for (Movimento movimento : transacao.getMovimentos()) {
            String tipoMovimento = movimento.getOperacao() == Conta.DEPOSITAR ? "Crédito" : "Débito";
            System.out.println();
            System.out.println("----------------------------------------");
            System.out.println("Data: " + movimento.getData());
            System.out.println("Tipo: " + tipoMovimento);
            System.out.println("Descrição: " + movimento.getHistorico());
            System.out.println("Valor: R$ " + formatarMoeda(movimento.getValor()));
            System.out.println("Saldo após movimentação: R$ " + formatarMoeda(movimento.getSaldoPosterior()));
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("SALDO FINAL: R$ " + formatarMoeda(conta.getSaldo()));
        System.out.println("========================================");
    }

    private static String formatarMoeda(float valor) {
        return String.format(Locale.forLanguageTag("pt-BR"), "%,.2f", valor);
    }

    private static boolean autorizarRelatorio(Scanner scanner, Validacao validacao) {
        for (int tentativa = 1; tentativa <= 3; tentativa++) {
            System.out.print("Usuário: ");
            String usuario = scanner.nextLine();
            System.out.print("Senha: ");
            String senha = scanner.nextLine();

            if (validacao.validar(usuario, senha)) {
                return true;
            }
            System.out.println("Usuário ou senha inválidos.");
        }

        System.out.print("Deseja redefinir o usuário e a senha? (s/n): ");
        String resposta = scanner.nextLine();
        if (!resposta.equalsIgnoreCase("s")) {
            return false;
        }

        String usuario;
        do {
            System.out.print("Informe o usuário para redefinição ou cadastro: ");
            usuario = scanner.nextLine();
            if (usuario.trim().isEmpty()) {
                System.out.println("O usuário não pode ficar vazio.");
            }
        } while (usuario.trim().isEmpty());
        boolean usuarioExistente = validacao.existeUsuario(usuario);

        String novaSenha;
        do {
            System.out.print("Nova senha (mínimo 6 caracteres, 1 dígito e um dos caracteres $, #, @): ");
            novaSenha = scanner.nextLine();
            if (!validacao.senhaValida(novaSenha)) {
                System.out.println("Senha inválida. Tente novamente.");
            }
        } while (!validacao.senhaValida(novaSenha));

        boolean redefinido = usuarioExistente
                ? validacao.redefinirSenha(usuario, novaSenha)
                : validacao.adicionarUsuario(usuario, novaSenha);
        if (!redefinido) {
            System.out.println("Não foi possível redefinir as credenciais.");
            return false;
        }

        System.out.println("Credenciais redefinidas. Faça login para visualizar o relatório.");
        for (int tentativa = 1; tentativa <= 3; tentativa++) {
            System.out.print("Usuário: ");
            String usuarioLogin = scanner.nextLine();
            System.out.print("Senha: ");
            String senhaLogin = scanner.nextLine();

            if (validacao.validar(usuarioLogin, senhaLogin)) {
                return true;
            }
            System.out.println("Usuário ou senha inválidos.");
        }
        return false;
    }
}