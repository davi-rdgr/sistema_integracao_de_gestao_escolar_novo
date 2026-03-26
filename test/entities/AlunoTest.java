package entities;

import java.time.LocalDate;
import org.junit.Test;
import static org.junit.Assert.*;

public class AlunoTest {

    private Aluno criarAlunoValido() {
        return new Aluno("João Silva", "joao@email.com", "joao.silva", "123.456.789-00", LocalDate.of(2000, 5, 15));
    }

    @Test
    public void testConstrutorComParametros() {
        Aluno aluno = criarAlunoValido();

        assertEquals("João Silva", aluno.getNome());
        assertEquals("joao@email.com", aluno.getEmail());
        assertEquals("joao.silva", aluno.getLogin());
        assertEquals("123.456.789-00", aluno.getCpf());
        assertEquals(LocalDate.of(2000, 5, 15), aluno.getDataNascimento());
    }

    @Test
    public void testConstrutorVazio() {
        Aluno aluno = new Aluno();

        assertNull(aluno.getNome());
        assertNull(aluno.getEmail());
    }

    @Test
    public void testSetNome() {
        Aluno aluno = criarAlunoValido();
        aluno.setNome("Maria Souza");

        assertEquals("Maria Souza", aluno.getNome());
    }

    @Test
    public void testSetTurma() {
        Aluno aluno = criarAlunoValido();
        aluno.setTurma("3A");

        assertEquals("3A", aluno.getTurma());
    }

    @Test
    public void testGetPerfilSempreRetornaAluno() {
        Aluno aluno = criarAlunoValido();

        assertEquals(Perfil.ALUNO, aluno.getPerfil());
    }

    @Test
    public void testSetIdEGetId() {
        Aluno aluno = criarAlunoValido();
        aluno.setId(42);
        
        assertEquals(42, aluno.getId());
    }

    @Test
    public void testNotasInicialmenteNulas() {
        Aluno aluno = criarAlunoValido();

        assertNull(aluno.getNotas());
    }
}