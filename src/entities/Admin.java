package entities;

import interfaces.Usuario;

public class Admin implements Usuario {

    private int id;
    private String login;

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getLogin() {
        return login;
    }

    @Override
    public Perfil getPerfil() {
        return Perfil.ADMIN;
    }

    @Override
    public String getNome() {
        return "Administrador";
    }

    @Override
    public String getEmail() {
        return "";
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLogin(String login) {
        this.login = login;
    }
}
