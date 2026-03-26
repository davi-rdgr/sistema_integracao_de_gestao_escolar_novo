package service;

import entities.Professor;
import java.util.List;
import utilities.ProfessorDAO;

public class ProfessorService {

    ProfessorDAO professorDAO = new ProfessorDAO();

    public boolean criarProfessor(Professor professor, int especialidade, String senha, int turmaId) {
        try {
            return professorDAO.criarProfessor(professor, senha, turmaId, especialidade);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluirProfessor(int usuarioId) {
        try {
            return professorDAO.excluirProfessor(usuarioId);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Professor> buscarTodos() {
        try {
            return professorDAO.buscarTodos();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean existeProfessorMesmaEspecialidade(int TurmaId, int professorId) {
        try {
            return professorDAO.existeProfessorMesmaEspecialidade(TurmaId, professorId);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
