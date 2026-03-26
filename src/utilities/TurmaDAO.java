package utilities;

import entities.Turma;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TurmaDAO {

    public String buscarTurmaPorAlunoId(int alunoId) {

        String sql = "SELECT t.nome FROM turma t JOIN matricula m ON m.turma_id = t.id WHERE m.aluno_id = ?";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, alunoId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("nome");
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar turma do aluno", e);
        }
    }

    public List<Turma> buscarPorProfessor(int professorId) {

        List<Turma> lista = new ArrayList<>();

        String sql = "SELECT t.id, t.nome, t.ano FROM turma t JOIN turma_professor tp ON t.id = tp.turma_id WHERE tp.professor_id = ?";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, professorId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Turma t = new Turma();
                    t.setId(rs.getInt("id"));
                    t.setNome(rs.getString("nome"));
                    t.setAno(rs.getInt("ano"));
                    lista.add(t);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar turmas do professor", e);
        }
        return lista;
    }

    public int criarTurma(String nome, int ano) {

        String sql = "INSERT INTO turma (nome, ano) VALUES (?, ?)";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, nome);
            stmt.setInt(2, ano);
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                throw new SQLException("Erro ao gerar ID da turma");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir turma", e);
        }
    }

    public List<Turma> buscarTodas() {

        List<Turma> turmas = new ArrayList<>();

        String sql = "SELECT id, nome, ano FROM turma";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Turma t = new Turma();
                t.setId(rs.getInt("id"));
                t.setNome(rs.getString("nome"));
                t.setAno(rs.getInt("ano"));
                turmas.add(t);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar turmas", e);
        }
        return turmas;
    }

    public boolean excluirTurma(int turmaId) {

        String sql = "DELETE FROM turma WHERE id = ?";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, turmaId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar turma", e);
        }
    }
}
