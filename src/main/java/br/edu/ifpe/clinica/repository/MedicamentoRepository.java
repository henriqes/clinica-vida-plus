package br.edu.ifpe.clinica.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.ifpe.clinica.model.Medicamento;

@Repository
public class MedicamentoRepository {

    private final JdbcTemplate jdbcTemplate;

    public MedicamentoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Medicamento> rowMapper = new RowMapper<Medicamento>() {

        @Override
        public Medicamento mapRow(ResultSet rs, int rowNum) throws SQLException {

            Medicamento medicamento = new Medicamento();

            medicamento.setCodigo(rs.getInt("codigo"));
            medicamento.setNome(rs.getString("nome"));
            medicamento.setDosagem(rs.getInt("dosagem"));
            medicamento.setTipoDosagem(rs.getString("tipo_dosagem"));
            medicamento.setDescricao(rs.getString("descricao"));
            medicamento.setObservacao(rs.getString("observacao"));

            return medicamento;
        }

    };


    public List<Medicamento> listarTodos() {

        String sql = """
                SELECT *
                FROM medicamento
                ORDER BY nome
                """;

        return jdbcTemplate.query(sql, rowMapper);

    }


    public Medicamento buscarPorCodigo(Integer codigo) {

        String sql = """
                SELECT *
                FROM medicamento
                WHERE codigo = ?
                """;

        return jdbcTemplate.queryForObject(sql, rowMapper, codigo);

    }


    public void salvar(Medicamento medicamento) {

        String sql = """
                INSERT INTO medicamento
                (nome, dosagem, tipo_dosagem, descricao, observacao)
                VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                medicamento.getNome(),
                medicamento.getDosagem(),
                medicamento.getTipoDosagem(),
                medicamento.getDescricao(),
                medicamento.getObservacao()
        );

    }



    public void atualizar(Medicamento medicamento) {

        String sql = """
                UPDATE medicamento
                SET nome = ?,
                    dosagem = ?,
                    tipo_dosagem = ?,
                    descricao = ?,
                    observacao = ?
                WHERE codigo = ?
                """;

        jdbcTemplate.update(
                sql,
                medicamento.getNome(),
                medicamento.getDosagem(),
                medicamento.getTipoDosagem(),
                medicamento.getDescricao(),
                medicamento.getObservacao(),
                medicamento.getCodigo()
        );

    }



    public void excluir(Integer codigo) {

        String sql = """
                DELETE FROM medicamento
                WHERE codigo = ?
                """;

        jdbcTemplate.update(sql, codigo);

    }

}