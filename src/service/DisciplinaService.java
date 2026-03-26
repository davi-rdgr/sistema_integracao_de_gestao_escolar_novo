package service;

import entities.Disciplina;
import java.util.List;
import utilities.DisciplinaDAO;

public class DisciplinaService {
    DisciplinaDAO disciplinaDAO = new DisciplinaDAO();

    public List<Disciplina> buscarPorProfessor(int professorId) {
        try {
            return disciplinaDAO.buscarPorProfessor(professorId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Disciplina> buscarTodas() {
        try {
            return disciplinaDAO.buscarTodas();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
