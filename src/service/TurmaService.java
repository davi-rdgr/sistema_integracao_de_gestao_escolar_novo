package service;

import entities.Turma;
import java.util.List;
import utilities.TurmaDAO;

public class TurmaService {
    private TurmaDAO turmaDAO = new TurmaDAO();

    public List<Turma> buscarTodas() {
        try {
            return turmaDAO.buscarTodas();
        } catch (Exception e) {
            System.out.println("Erro ao buscar turmas: " + e.getMessage());
            return null;
        }
    }

    public List<Turma> buscarPorProfessor(int professorId) {
        try {
            return turmaDAO.buscarPorProfessor(professorId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean criarTurma(String nome, int ano) {
        try {
            int turmaId = turmaDAO.criarTurma(nome, ano);

            return turmaId > 0;

        } catch (Exception e) {
            System.out.println("Erro ao criar turma: " + e.getMessage());
            return false;
        }
    }

    public boolean excluirTurma(int turmaId) {
        try {
            return turmaDAO.excluirTurma(turmaId);
        } catch (Exception e) {
            System.out.println("Erro ao excluir turma: " + e.getMessage());
            return false;
        }
    }
}
