package service;

import entities.Aluno;
import entities.Nota;
import java.util.ArrayList;
import java.util.List;
import utilities.NotaDAO;
import utilities.AlunoDAO;

public class AlunoService {
    private NotaDAO notaDAO = new NotaDAO();
    private AlunoDAO alunoDAO = new AlunoDAO();

    public Aluno carregarCompleto(Aluno aluno) {
        try {
            List<Nota> notas = notaDAO.buscarPorAlunoId(aluno.getId());
            aluno.setNotas(notas);
            
            return aluno;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return aluno;
    }

    public List<Aluno> buscarPorTurma(int turmaId) {
        try {
            return alunoDAO.buscarPorTurma(turmaId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public boolean criarAluno(Aluno aluno, String senha, int turmaId) {
        try {
            return alunoDAO.criarAluno(aluno, senha, turmaId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean excluirAluno(int alunoId) {
        try {
            return alunoDAO.excluirAluno(alunoId);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
