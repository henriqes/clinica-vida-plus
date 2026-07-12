package br.edu.ifpe.clinica.repository;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.ifpe.clinica.model.Prontuario;
import br.edu.ifpe.clinica.model.Receituario;

@Repository
public class ReceituarioRepository {

    private final JdbcTemplate jdbcTemplate;

    public ReceituarioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Receituario> rowMapper = new RowMapper<Receituario>() {

        @Override
        public Receituario mapRow(ResultSet rs, int rowNum) throws SQLException {

            Receituario receituario = new Receituario();

            receituario.setCodigo(rs.getInt("codigo"));
            receituario.setObservacao(rs.getString("observacao"));

            Prontuario prontuario = new Prontuario();
            prontuario.setCodigo(rs.getInt("prontuario_id"));

            receituario.setProntuario(prontuario);

            return receituario;
        }

    };

    // =====================================================
    // SALVAR
    // =====================================================

    public void salvar(Receituario receituario) {

        String sql = """
                INSERT INTO receituario
                (observacao, prontuario_id)
                VALUES (?, ?)
                """;

        jdbcTemplate.update(
                sql,
                receituario.getObservacao(),
                receituario.getProntuario().getCodigo()
        );
    }

    // =====================================================
    // BUSCAR PELO PRONTUÁRIO
    // =====================================================

    public Receituario buscarPorProntuario(Integer codigoProntuario) {

        String sql = """
                SELECT *
                FROM receituario
                WHERE prontuario_id = ?
                """;

        var lista = jdbcTemplate.query(
                sql,
                rowMapper,
                codigoProntuario
        );

        if (lista.isEmpty()) {
            return null;
        }

        return lista.get(0);
    }

    // =====================================================
    // BUSCAR PELO CÓDIGO
    // =====================================================

    public Receituario buscarPorCodigo(Integer codigo) {

        String sql = """
            SELECT
                r.codigo,
                r.observacao,
                r.prontuario_id,
                p.consulta_id

            FROM receituario r

            JOIN prontuario p
                 ON p.codigo = r.prontuario_id

            WHERE r.codigo = ?
        """;

        var lista = jdbcTemplate.query(sql, (rs, rowNum) -> {

            Receituario receituario = new Receituario();

            receituario.setCodigo(
                    rs.getInt("codigo"));

            receituario.setObservacao(
                    rs.getString("observacao"));



            Prontuario prontuario = new Prontuario();

            prontuario.setCodigo(
                    rs.getInt("prontuario_id"));



            br.edu.ifpe.clinica.model.Consulta consulta =
                    new br.edu.ifpe.clinica.model.Consulta();

            consulta.setCodigo(
                    rs.getInt("consulta_id"));



            prontuario.setConsulta(consulta);

            receituario.setProntuario(prontuario);

            return receituario;

        }, codigo);


        if (lista.isEmpty()) {
            return null;
        }

        return lista.get(0);

    }

}