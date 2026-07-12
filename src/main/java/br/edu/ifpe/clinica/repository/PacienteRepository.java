package br.edu.ifpe.clinica.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.ifpe.clinica.model.Paciente;

@Repository
public class PacienteRepository {

    private final JdbcTemplate jdbcTemplate;

    public PacienteRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Paciente> rowMapper = new RowMapper<Paciente>() {

        @Override
        public Paciente mapRow(ResultSet rs, int rowNum) throws SQLException {

            Paciente paciente = new Paciente();

            paciente.setCpf(rs.getString("cpf"));
            paciente.setNome(rs.getString("nome"));
            paciente.setEndereco(rs.getString("endereco"));
            paciente.setContato(rs.getString("contato"));
            paciente.setPlanoSaude(rs.getString("plano_saude"));

            return paciente;
        }

    };

    public List<Paciente> listarTodos() {

        String sql = "SELECT * FROM paciente ORDER BY nome";

        return jdbcTemplate.query(sql, rowMapper);

    }

    public Paciente buscarPorCpf(String cpf) {

        String sql = "SELECT * FROM paciente WHERE cpf = ?";

        return jdbcTemplate.queryForObject(sql, rowMapper, cpf);

    }

    public void salvar(Paciente paciente) {

        String sql = """
                INSERT INTO paciente
                (cpf, nome, endereco, contato, plano_saude)
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                paciente.getCpf(),
                paciente.getNome(),
                paciente.getEndereco(),
                paciente.getContato(),
                paciente.getPlanoSaude());

    }

    public void atualizar(Paciente paciente) {

        String sql = """
                UPDATE paciente
                SET nome = ?,
                    endereco = ?,
                    contato = ?,
                    plano_saude = ?
                WHERE cpf = ?
                """;

        jdbcTemplate.update(
                sql,
                paciente.getNome(),
                paciente.getEndereco(),
                paciente.getContato(),
                paciente.getPlanoSaude(),
                paciente.getCpf());

    }

    public void excluir(String cpf) {

        // Apaga os itens dos receituários
        jdbcTemplate.update("""
            DELETE FROM item_receituario
            WHERE receituario_id IN (

                SELECT codigo FROM (
                    SELECT r.codigo
                    FROM receituario r
                    JOIN prontuario p
                        ON r.prontuario_id = p.codigo
                    JOIN consulta c
                        ON p.consulta_id = c.codigo
                    WHERE c.cpf_paciente = ?

                ) x

            )
        """, cpf);

        // Apaga os receituários
        jdbcTemplate.update("""
            DELETE FROM receituario
            WHERE prontuario_id IN (

                SELECT codigo FROM (
                    SELECT p.codigo
                    FROM prontuario p
                    JOIN consulta c
                        ON p.consulta_id = c.codigo
                    WHERE c.cpf_paciente = ?

                ) x

            )
        """, cpf);

        // Apaga os prontuários
        jdbcTemplate.update("""
            DELETE FROM prontuario
            WHERE consulta_id IN (

                SELECT codigo FROM (
                    SELECT codigo
                    FROM consulta
                    WHERE cpf_paciente = ?

                ) x

            )
        """, cpf);

        // Apaga as consultas
        jdbcTemplate.update("""
            DELETE FROM consulta
            WHERE cpf_paciente = ?
        """, cpf);

        // Finalmente apaga o paciente
        jdbcTemplate.update("""
            DELETE FROM paciente
            WHERE cpf = ?
        """, cpf);

    }

}
