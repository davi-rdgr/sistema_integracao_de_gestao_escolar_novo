package utilities;

import entities.Professor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.*;

public class MateriaDAO {

    public Professor buscarPorProfessor(int professorId) {
        String sql = "SELECT id, nome, especialidade FROM professor WHERE id = ?";

        try (Connection conn = ConnectionDAO.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, professorId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Professor p = new Professor();
                    p.setId(rs.getInt("id"));
                    p.setNome(rs.getString("nome"));
                    p.setEspecialidade(rs.getString("especialidade"));
                    return p;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar professor", e);
        }
        return null;
    }
}