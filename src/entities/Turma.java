package entities;

public class Turma {

    private int id;
    private String nome;
    private int ano;
    private int professorId;

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getAno() {
        return ano;
    }

    public int getProfessorId() {
        return professorId;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void setProfessorId(int professorId) {
        this.professorId = professorId;
    }

    @Override
    public String toString() {
        return "id:" + id + ", " + nome + " (" + ano + ")";
    }

}
