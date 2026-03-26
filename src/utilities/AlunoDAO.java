package utilities;

import entities.Aluno;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class AlunoDAO {

    private NotaDAO notaDAO = new NotaDAO();

    public List<Aluno> buscarPorTurma(int turmaId) {
        List<Aluno> lista = new ArrayList<>();

        String sql = "SELECT a.id, a.nome, a.usuario_id FROM aluno a JOIN matricula m ON m.aluno_id = a.id WHERE m.turma_id = ?";
        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, turmaId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Aluno a = new Aluno();
                a.setId(rs.getInt("id"));
                a.setNome(rs.getString("nome"));
                a.setUsuarioId(rs.getInt("usuario_id"));
                lista.add(a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean criarAluno(Aluno aluno, String senha, int turmaId) {
        String sqlUsuario = "INSERT INTO usuario (login, senha, perfil) VALUES (?, ?, 'ALUNO')";
        String sqlAluno = "INSERT INTO aluno (usuario_id, nome, email, cpf, data_nascimento) VALUES (?, ?, ?, ?, ?)";
        String sqlMatricula = "INSERT INTO matricula (aluno_id, turma_id, data_matricula) VALUES (?, ?, CURRENT_DATE)";

        Connection conn = null;
        try {
            conn = ConnectionDAO.getConnection();
            conn.setAutoCommit(false);

            PreparedStatement stmtUsuario = conn.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS);
            stmtUsuario.setString(1, aluno.getLogin());
            stmtUsuario.setString(2, senha);
            stmtUsuario.executeUpdate();

            ResultSet rsUser = stmtUsuario.getGeneratedKeys();
            rsUser.next();
            int usuarioId = rsUser.getInt(1);

            PreparedStatement stmtAluno = conn.prepareStatement(sqlAluno, Statement.RETURN_GENERATED_KEYS);
            stmtAluno.setInt(1, usuarioId);
            stmtAluno.setString(2, aluno.getNome());
            stmtAluno.setString(3, aluno.getEmail());
            stmtAluno.setString(4, aluno.getCpf());
            stmtAluno.setDate(5, Date.valueOf(aluno.getDataNascimento()));
            stmtAluno.executeUpdate();

            ResultSet rsAluno = stmtAluno.getGeneratedKeys();
            rsAluno.next();
            int alunoId = rsAluno.getInt(1);

            PreparedStatement stmtMatricula = conn.prepareStatement(sqlMatricula);
            stmtMatricula.setInt(1, alunoId);
            stmtMatricula.setInt(2, turmaId);
            stmtMatricula.executeUpdate();

            conn.commit();
            return true;

        } catch (Exception e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            throw new RuntimeException("Erro ao criar aluno", e);

        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean excluirAluno(int alunoId) {
        String sql = "DELETE FROM usuario WHERE id = ?";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, alunoId);
            stmt.executeUpdate();

            return true;
        } catch (Exception e) {
            throw new RuntimeException("Erro ao excluir aluno", e);
        }
    }
}
