package utilities;

import entities.Professor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {

    public List<Professor> buscarTodos() {

        List<Professor> lista = new ArrayList<>();

        String sql = "SELECT id, nome, email, especialidade, usuario_id FROM professor";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Professor p = new Professor();

                p.setId(rs.getInt("id"));
                p.setNome(rs.getString("nome"));
                p.setEmail(rs.getString("email"));
                p.setEspecialidade(rs.getString("especialidade"));
                p.setUsuarioId(rs.getInt("usuario_id"));
                lista.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar professores", e);
        }
        return lista;
    }

    public boolean criarProfessor(Professor professor, String senha, int turmaId, int disciplinaId) {

        String sqlUsuario = "INSERT INTO usuario (login, senha, perfil) VALUES (?, ?, 'PROFESSOR')";
        String sqlProfessor = "INSERT INTO professor (nome, email, especialidade, usuario_id) VALUES (?, ?, ?, ?)";
        String sqlProfessorDisciplina = "INSERT INTO professor_disciplina (professor_id, disciplina_id) VALUES (?, ?)";
        String sqlTurmaProfessor = "INSERT INTO turma_professor (turma_id, professor_id, disciplina_id) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionDAO.getConnection()) {
            conn.setAutoCommit(false);

            int usuarioId;
            int professorId;

            try (PreparedStatement stmtUsuario = conn.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {
                stmtUsuario.setString(1, professor.getLogin());
                stmtUsuario.setString(2, senha);
                stmtUsuario.executeUpdate();

                try (ResultSet rs = stmtUsuario.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException("Erro ao gerar usuário");
                    }
                    usuarioId = rs.getInt(1);
                }
            }

            try (PreparedStatement stmtProfessor = conn.prepareStatement(sqlProfessor, Statement.RETURN_GENERATED_KEYS)) {
                stmtProfessor.setString(1, professor.getNome());
                stmtProfessor.setString(2, professor.getEmail());
                stmtProfessor.setString(3, professor.getEspecialidade());
                stmtProfessor.setInt(4, usuarioId);
                stmtProfessor.executeUpdate();

                try (ResultSet rs = stmtProfessor.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException("Erro ao gerar professor");
                    }
                    professorId = rs.getInt(1);
                }
            }

            try (PreparedStatement stmtProfDisc = conn.prepareStatement(sqlProfessorDisciplina)) {
                stmtProfDisc.setInt(1, professorId);
                stmtProfDisc.setInt(2, disciplinaId);
                stmtProfDisc.executeUpdate();
            }

            try (PreparedStatement stmtTurmaProf = conn.prepareStatement(sqlTurmaProfessor)) {
                stmtTurmaProf.setInt(1, turmaId);
                stmtTurmaProf.setInt(2, professorId);
                stmtTurmaProf.setInt(3, disciplinaId);
                stmtTurmaProf.executeUpdate();
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar professor", e);
        }
    }

    public boolean professorTemTurma(int professorId) {

        String sql = "SELECT COUNT(*) FROM turma WHERE professor_id = ?";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, professorId);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
                return false;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar turma do professor", e);
        }
    }

    public boolean excluirProfessor(int usuarioId) {

        String delUsuario = "DELETE FROM usuario WHERE id = ?";

        try (Connection conn = ConnectionDAO.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement u = conn.prepareStatement(delUsuario)) {
                u.setInt(1, usuarioId);
                u.executeUpdate();
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir professor", e);
        }
    }

    public boolean existeProfessorMesmaEspecialidade(int turmaId, int disciplinaId) {

        String sql = "SELECT EXISTS(SELECT 1 FROM turma_professor WHERE turma_id = ? AND disciplina_id = ?)";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, turmaId);
            stmt.setInt(2, disciplinaId);
            var rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getBoolean(1);
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar professor na turma", e);
        }

    }
}
