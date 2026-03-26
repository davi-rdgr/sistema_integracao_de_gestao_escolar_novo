package service;

import interfaces.Usuario;
import utilities.UsuarioDAO;

public class LoginService {
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    public Usuario login(String login, String senha) {
        if (login == null || login.isBlank() || senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("Login ou senha inválidos");
        }
        return usuarioDAO.login(login, senha);
    }
}
