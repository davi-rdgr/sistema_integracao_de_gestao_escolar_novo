package service;

import entities.Professor;
import java.util.List;
import utilities.MateriaDAO;

public class MateriaService {
    MateriaDAO materiaDAO = new MateriaDAO();

    public List<Professor> buscarPorProfessor(int professorId) {
        if (professorId <= 0) {
            throw new IllegalArgumentException("Professor inválido");
        }
        return (List<Professor>) materiaDAO.buscarPorProfessor(professorId);
    }
}
