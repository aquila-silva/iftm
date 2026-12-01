package src.classes;

import java.util.HashMap;
import java.util.Map;

public class Validacao {

    private final Map<String, String> usuariosAutorizados;

    public Validacao(Map<String, String> usuariosAutorizados) {
        if (usuariosAutorizados == null) {
            throw new IllegalArgumentException("A lista de usuários autorizados não pode ser nula");
        }
        this.usuariosAutorizados = new HashMap<>(usuariosAutorizados);
    }

    public boolean validar(String usuario, String senha) {
        if (usuario == null || senha == null) {
            return false;
        }
        String senhaAutorizada = usuariosAutorizados.get(usuario);
        return senha.equals(senhaAutorizada);
    }

    public boolean existeUsuario(String usuario) {
        return usuario != null && usuariosAutorizados.containsKey(usuario);
    }

    public boolean redefinirSenha(String usuario, String novaSenha) {
        if (!existeUsuario(usuario) || !senhaValida(novaSenha)) {
            return false;
        }
        usuariosAutorizados.put(usuario, novaSenha);
        return true;
    }

    public boolean adicionarUsuario(String usuario, String senha) {
        if (usuario == null || usuario.trim().isEmpty() || existeUsuario(usuario) || !senhaValida(senha)) {
            return false;
        }
        usuariosAutorizados.put(usuario, senha);
        return true;
    }

    public boolean senhaValida(String senha) {
        if (senha == null || senha.length() < 6) {
            return false;
        }

        boolean temDigito = false;
        boolean temCaracterEspecial = false;
        for (int i = 0; i < senha.length(); i++) {
            char caractere = senha.charAt(i);
            if (caractere >= '0' && caractere <= '9') {
                temDigito = true;
            }
            if (caractere == '$' || caractere == '#' || caractere == '@') {
                temCaracterEspecial = true;
            }
        }
        return temDigito && temCaracterEspecial;
    }
}
