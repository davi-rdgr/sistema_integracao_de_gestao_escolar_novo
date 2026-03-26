package ui;

import entities.Admin;
import entities.Aluno;
import entities.Professor;
import interfaces.Usuario;

public class TelaRouter {
    public static void abrirTela(Usuario usuario) {
        switch (usuario.getPerfil()) {
            case ALUNO:
                new TelaAluno((Aluno) usuario).setVisible(true);
                break;
            case PROFESSOR:
                new TelaProfessor((Professor) usuario).setVisible(true);
                break;
            case ADMIN:
                new TelaAdmin((Admin) usuario).setVisible(true);
                break;
        }
    }
}
