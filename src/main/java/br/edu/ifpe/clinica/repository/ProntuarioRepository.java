package br.edu.ifpe.clinica.repository;

import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.ifpe.clinica.model.Prontuario;
import br.edu.ifpe.clinica.model.Consulta;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class ProntuarioRepository {


    private final JdbcTemplate jdbcTemplate;


    public ProntuarioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }



    private final RowMapper<Prontuario> rowMapper =
            new RowMapper<Prontuario>() {

        @Override
        public Prontuario mapRow(ResultSet rs, int rowNum)
                throws SQLException {

            Prontuario prontuario = new Prontuario();

            prontuario.setCodigo(
                    rs.getInt("codigo")
            );

            prontuario.setDescricao(
                    rs.getString("descricao")
            );

            prontuario.setObservacao(
                    rs.getString("observacao")
            );

            Consulta consulta = new Consulta();
            consulta.setCodigo(rs.getInt("consulta_id"));

            prontuario.setConsulta(consulta);

            return prontuario;
        }
    };


    public void salvar(Prontuario prontuario) {


        String sql = """
                INSERT INTO prontuario
                (descricao, observacao, consulta_id)
                VALUES (?, ?, ?)
                """;


        jdbcTemplate.update(
                sql,
                prontuario.getDescricao(),
                prontuario.getObservacao(),
                prontuario.getConsulta().getCodigo()
        );

    }




    public Prontuario buscarPorConsulta(Integer codigoConsulta) {


        String sql = """
                SELECT *
                FROM prontuario
                WHERE consulta_id = ?
                """;


        try {

            return jdbcTemplate.queryForObject(
                    sql,
                    rowMapper,
                    codigoConsulta
            );


        } catch (Exception e) {

            return null;

        }

    }
    
    
    public Prontuario buscarPorCodigo(Integer codigo) {

        String sql = """
                SELECT *
                FROM prontuario
                WHERE codigo = ?
                """;

        try {

            return jdbcTemplate.queryForObject(
                    sql,
                    rowMapper,
                    codigo
            );

        } catch (Exception e) {

            return null;

        }
    }

}