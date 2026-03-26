package entities;

import interfaces.Usuario;

public class Professor implements Usuario {

    private int id;
    private int usuarioId;
    private String login;
    private String nome;
    private String email;
    private String especialidade;

    public Professor(String nome, String email, String login) {
        this.nome = nome;
        this.email = email;
        this.login = login;
    }

    public Professor() {
    }

    ;

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getLogin() {
        return login;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public Perfil getPerfil() {
        return Perfil.PROFESSOR;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public String getEspecialidade() {
        return this.especialidade;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public String toString() {
        return this.getNome();
    }
}
