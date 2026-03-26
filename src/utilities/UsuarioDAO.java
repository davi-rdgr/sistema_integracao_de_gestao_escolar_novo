package utilities;

import entities.*;
import interfaces.Usuario;
import java.sql.*;

public class UsuarioDAO {

    public Usuario login(String login, String senha) {

        String sql = """
            SELECT u.id AS usuario_id, u.login, u.perfil,
            a.id AS aluno_id, a.nome AS nome_aluno, a.email AS email_aluno, a.cpf, a.data_nascimento,
            p.id AS professor_id, p.nome AS nome_prof, p.email AS email_prof, p.especialidade
            FROM usuario u
            LEFT JOIN aluno a ON a.usuario_id = u.id
            LEFT JOIN matricula m ON m.aluno_id = a.id
            LEFT JOIN turma t ON t.id = m.turma_id
            LEFT JOIN professor p ON p.usuario_id = u.id
            WHERE u.login = ? AND u.senha = ?
        """;

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, login);
            stmt.setString(2, senha);

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Perfil perfil = Perfil.valueOf(rs.getString("perfil"));
                return switch (perfil) {
                    case ALUNO -> montarAluno(rs);
                    case PROFESSOR -> montarProfessor(rs);
                    case ADMIN -> montarAdmin(rs);
                };
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao realizar login", e);
        }
    }

    private Aluno montarAluno(ResultSet rs) throws SQLException {

        Aluno aluno = new Aluno();

        aluno.setId(rs.getInt("aluno_id"));
        aluno.setUsuarioId(rs.getInt("usuario_id"));
        aluno.setLogin(rs.getString("login"));
        aluno.setNome(rs.getString("nome_aluno"));
        aluno.setEmail(rs.getString("email_aluno"));
        aluno.setCpf(rs.getString("cpf"));
        Date data = rs.getDate("data_nascimento");
        
        if (data != null) {
            aluno.setDataNascimento(data.toLocalDate());
        }
        return aluno;
    }

    private Professor montarProfessor(ResultSet rs) throws SQLException {

        Professor prof = new Professor();

        prof.setId(rs.getInt("professor_id"));
        prof.setUsuarioId(rs.getInt("usuario_id"));
        prof.setLogin(rs.getString("login"));
        prof.setNome(rs.getString("nome_prof"));
        prof.setEmail(rs.getString("email_prof"));
        prof.setEspecialidade(rs.getString("especialidade"));
        return prof;
    }

    private Admin montarAdmin(ResultSet rs) throws SQLException {

        Admin admin = new Admin();

        admin.setId(rs.getInt("usuario_id"));
        admin.setLogin(rs.getString("login"));
        return admin;
    }
}