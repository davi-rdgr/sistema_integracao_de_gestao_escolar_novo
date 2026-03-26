package entities;

public class Disciplina {

    private int id;
    private String nome;
    private int carga_horaria;

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getCarga_horaria() {
        return carga_horaria;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCarga_horaria(int carga_horaria) {
        this.carga_horaria = carga_horaria;
    }

    public String toString() {
        return nome;
    }
}
