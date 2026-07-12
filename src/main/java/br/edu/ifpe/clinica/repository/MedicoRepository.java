package br.edu.ifpe.clinica.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.ifpe.clinica.model.Medico;

@Repository
public class MedicoRepository {

    private final JdbcTemplate jdbcTemplate;

    public MedicoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Medico> rowMapper = new RowMapper<Medico>() {

        @Override
        public Medico mapRow(ResultSet rs, int rowNum) throws SQLException {

            Medico medico = new Medico();

            medico.setCrm(rs.getString("crm"));
            medico.setNome(rs.getString("nome"));
            medico.setEspecialidade(rs.getString("especialidade"));
            medico.setContato(rs.getString("contato"));
            medico.setSenha(rs.getString("senha"));

            return medico;
        }

    };

    public List<Medico> listarTodos() {

        String sql = "SELECT * FROM medico ORDER BY nome";

        return jdbcTemplate.query(sql, rowMapper);

    }

    public Medico buscarPorCrm(String crm) {

        String sql = "SELECT * FROM medico WHERE crm = ?";

        return jdbcTemplate.queryForObject(sql, rowMapper, crm);

    }

    public void salvar(Medico medico) {

        String sql = """
                INSERT INTO medico
                (crm, nome, especialidade, contato, senha)
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                medico.getCrm(),
                medico.getNome(),
                medico.getEspecialidade(),
                medico.getContato(),
                medico.getSenha());

    }

    public void atualizar(Medico medico) {

        String sql = """
                UPDATE medico
                SET nome = ?,
                    especialidade = ?,
                    contato = ?,
                    senha = ?
                WHERE crm = ?
                """;

        jdbcTemplate.update(
                sql,
                medico.getNome(),
                medico.getEspecialidade(),
                medico.getContato(),
                medico.getSenha(),
                medico.getCrm());

    }

    public void excluir(String crm) {

        String sql = """
                DELETE FROM medico
                WHERE crm = ?
                """;

        jdbcTemplate.update(sql, crm);

    }

}