package utilities;

import entities.Aluno;
import entities.Nota;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class NotaDAO {

    public List<Nota> buscarPorAlunoId(int alunoId) {
        List<Nota> notas = new ArrayList<>();

        String sql = "SELECT n.id, n.valor, d.nome AS disciplina FROM nota n JOIN matricula m ON m.id = n.matricula_id JOIN disciplina d ON d.id = n.disciplina_id WHERE m.aluno_id = ?";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, alunoId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Nota nota = new Nota();
                    nota.setId(rs.getInt("id"));
                    nota.setValor(rs.getDouble("valor"));
                    nota.setDisciplina(rs.getString("disciplina"));
                    notas.add(nota);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar notas do aluno", e);
        }
        return notas;
    }

    public List<Nota> buscarPorTurma(int turmaId) {

        List<Nota> notas = new ArrayList<>();

        String sql = "SELECT n.id, n.valor, d.nome AS disciplina, a.id   AS aluno_id, a.nome AS aluno_nome FROM nota n JOIN matricula m ON m.id = n.matricula_id JOIN aluno a ON a.id = m.aluno_id JOIN disciplina d ON d.id = n.disciplina_id WHERE m.turma_id = ?";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, turmaId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Nota nota = new Nota();
                    nota.setId(rs.getInt("id"));
                    nota.setValor(rs.getDouble("valor"));
                    nota.setDisciplina(rs.getString("disciplina"));

                    Aluno aluno = new Aluno();
                    aluno.setId(rs.getInt("aluno_id"));
                    aluno.setNome(rs.getString("aluno_nome"));
                    nota.setAluno(aluno);
                    notas.add(nota);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar notas da turma", e);
        }
        return notas;
    }

    public boolean atualizarNota(int idNota, double valor) {
        String sql = "UPDATE nota SET valor = ? WHERE id = ?";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, valor);
            stmt.setInt(2, idNota);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar nota", e);
        }
    }

    public boolean inserirNota(int alunoId, int turmaId, String nomeDisciplina, double valor) {
        String sqlMatricula = "SELECT id FROM matricula WHERE aluno_id = ? AND turma_id = ?";
        String sqlDisciplina = "SELECT id FROM disciplina WHERE nome = ?";
        String sqlInsert = "INSERT INTO nota (matricula_id, disciplina_id, valor) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionDAO.getConnection()) {
            int matriculaId;

            try (PreparedStatement stmtMat = conn.prepareStatement(sqlMatricula)) {
                stmtMat.setInt(1, alunoId);
                stmtMat.setInt(2, turmaId);

                try (ResultSet rs = stmtMat.executeQuery()) {
                    if (!rs.next()) {
                        throw new RuntimeException("Matrícula não encontrada");
                    }
                    matriculaId = rs.getInt("id");
                }
            }
            int disciplinaId;

            try (PreparedStatement stmtDisc = conn.prepareStatement(sqlDisciplina)) {
                stmtDisc.setString(1, nomeDisciplina);

                try (ResultSet rs = stmtDisc.executeQuery()) {
                    if (!rs.next()) {
                        throw new RuntimeException("Disciplina não encontrada");
                    }
                    disciplinaId = rs.getInt("id");
                }
            }

            try (PreparedStatement stmtInsert = conn.prepareStatement(sqlInsert)) {
                stmtInsert.setInt(1, matriculaId);
                stmtInsert.setInt(2, disciplinaId);
                stmtInsert.setDouble(3, valor);
                return stmtInsert.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir nota", e);
        }
    }

    public List<Nota> buscarPorDisciplina(int turmaId, int professorId) {

        List<Nota> notas = new ArrayList<>();

        String sql = """
                     SELECT n.id, n.valor, d.nome AS disciplina, a.id AS aluno_id, a.nome AS aluno_nome FROM nota n JOIN matricula m ON m.id = n.matricula_id JOIN aluno a ON a.id = m.aluno_id JOIN disciplina d ON d.id = n.disciplina_id 
                     JOIN turma_professor tp ON tp.turma_id = m.turma_id AND tp.disciplina_id = n.disciplina_id WHERE m.turma_id = ? AND tp.professor_id = ?
                    """;

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, turmaId);
            stmt.setInt(2, professorId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Nota nota = new Nota();
                    nota.setId(rs.getInt("id"));
                    nota.setValor(rs.getDouble("valor"));
                    nota.setDisciplina(rs.getString("disciplina"));

                    Aluno aluno = new Aluno();
                    aluno.setId(rs.getInt("aluno_id"));
                    aluno.setNome(rs.getString("aluno_nome"));
                    nota.setAluno(aluno);
                    notas.add(nota);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar notas da disciplina", e);
        }
        return notas;
    }
}
