package entities;

import interfaces.Usuario;
import java.time.LocalDate;
import java.util.List;

public class Aluno implements Usuario {

    private int id;
    private int usuarioId;
    private String login;
    private String nome;
    private String email;
    private String cpf;
    private String turma;
    private LocalDate dataNascimento;
    private List<Nota> notas;

    public Aluno(String nome, String email, String login, String cpf, LocalDate dataNascimento) {
        this.nome = nome;
        this.email = email;
        this.login = login;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public Aluno() {
    }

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
        return Perfil.ALUNO;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTurma() {
        return turma;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public List<Nota> getNotas() {
        return notas;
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

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setTurma(String turma) {
        this.turma = turma;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setNotas(List<Nota> notas) {
        this.notas = notas;
    }
}
