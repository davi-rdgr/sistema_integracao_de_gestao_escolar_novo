package utilities;

import entities.Disciplina;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class DisciplinaDAO {

    public List<Disciplina> buscarPorProfessor(int professorId) {
        List<Disciplina> lista = new ArrayList<>();

        String sql = "SELECT d.* FROM disciplina d JOIN professor_disciplina pd ON d.id = pd.disciplina_id WHERE pd.professor_id = ?";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, professorId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Disciplina d = new Disciplina();
                d.setId(rs.getInt("id"));
                d.setNome(rs.getString("nome"));
                d.setCarga_horaria(rs.getInt("carga_horaria"));
                lista.add(d);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar disciplinas do professor", e);
        }
        return lista;
    }

    public List<Disciplina> buscarTodas() {
        List<Disciplina> lista = new ArrayList<>();

        String sql = "SELECT id, nome FROM disciplina";
        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Disciplina d = new Disciplina();
                d.setId(rs.getInt("id"));
                d.setNome(rs.getString("nome"));
                lista.add(d);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar disciplinas", e);
        }
        return lista;
    }

}
