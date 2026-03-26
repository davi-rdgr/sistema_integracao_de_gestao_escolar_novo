package service;

import entities.Nota;
import java.util.List;
import utilities.NotaDAO;

public class NotaService {
    private NotaDAO dao = new NotaDAO();

    public boolean inserirNota(int alunoId, int turmaId, String especialidade, double valor) {
        try {
            dao.inserirNota(alunoId, turmaId, especialidade, valor);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Nota> buscarPorTurma(int turmaId) {
        try {
            return dao.buscarPorTurma(turmaId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean atualizarNota(int idNota, double valor) {
        try {
            dao.atualizarNota(idNota, valor);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Nota> buscarPorDisciplina(int turmaId, int professorId) {
        try {
            return dao.buscarPorDisciplina(turmaId, professorId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
