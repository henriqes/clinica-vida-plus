package br.edu.ifpe.clinica.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import java.time.LocalDateTime;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import br.edu.ifpe.clinica.model.Consulta;
import br.edu.ifpe.clinica.model.Medico;
import br.edu.ifpe.clinica.model.Paciente;

@Repository
public class ConsultaRepository {

    private final JdbcTemplate jdbcTemplate;


    public ConsultaRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }



    private final RowMapper<Consulta> rowMapperCompleto =
            new RowMapper<Consulta>() {

        @Override
        public Consulta mapRow(ResultSet rs, int rowNum)
                throws SQLException {


            Consulta consulta = new Consulta();


            consulta.setCodigo(rs.getInt("codigo"));

            if(rs.getTimestamp("data_hora") != null) {
                consulta.setDataHora(
                    rs.getTimestamp("data_hora")
                    .toLocalDateTime()
                );
            }


            if(rs.getTimestamp("data_hora_volta") != null) {

                consulta.setDataHoraVolta(
                    rs.getTimestamp("data_hora_volta")
                    .toLocalDateTime()
                );

            }


            consulta.setObservacao(
                rs.getString("observacao")
            );



            Paciente paciente = new Paciente();

            paciente.setCpf(
                rs.getString("cpf")
            );

            paciente.setNome(
                rs.getString("paciente_nome")
            );

            paciente.setContato(
                rs.getString("paciente_contato")
            );



            Medico medico = new Medico();

            medico.setCrm(
                rs.getString("crm")
            );

            medico.setNome(
                rs.getString("medico_nome")
            );

            medico.setEspecialidade(
                rs.getString("especialidade")
            );



            consulta.setPaciente(paciente);

            consulta.setMedico(medico);



            return consulta;

        }

    };




    public List<Consulta> listarTodos() {


        String sql = """

        SELECT 
            c.codigo,
            c.data_hora,
            c.data_hora_volta,
            c.observacao,

            p.cpf,
            p.nome AS paciente_nome,
            p.contato AS paciente_contato,

            m.crm,
            m.nome AS medico_nome,
            m.especialidade


        FROM consulta c

        JOIN paciente p
        ON p.cpf = c.cpf_paciente

        JOIN medico m
        ON m.crm = c.crm_medico


        ORDER BY c.data_hora DESC

        """;


        return jdbcTemplate.query(
                sql,
                rowMapperCompleto
        );

    }





    public List<Consulta> listarPendentesPorMedico(String crm) {

        String sql = """

            SELECT
                c.codigo,
                c.data_hora,
                c.data_hora_volta,
                c.observacao,

                p.cpf,
                p.nome AS paciente_nome,
                p.contato AS paciente_contato,

                m.crm,
                m.nome AS medico_nome,
                m.especialidade

            FROM consulta c

            JOIN paciente p
                ON p.cpf = c.cpf_paciente

            JOIN medico m
                ON m.crm = c.crm_medico

            LEFT JOIN prontuario pr
                ON pr.consulta_id = c.codigo

            WHERE c.crm_medico = ?
              AND pr.codigo IS NULL

            ORDER BY c.data_hora

        """;

        return jdbcTemplate.query(
                sql,
                rowMapperCompleto,
                crm
        );
    }

    
    public List<Consulta> listarRealizadasPorMedico(String crm) {

        String sql = """

            SELECT
                c.codigo,
                c.data_hora,
                c.data_hora_volta,
                c.observacao,

                p.cpf,
                p.nome AS paciente_nome,
                p.contato AS paciente_contato,

                m.crm,
                m.nome AS medico_nome,
                m.especialidade

            FROM consulta c

            JOIN paciente p
                ON p.cpf = c.cpf_paciente

            JOIN medico m
                ON m.crm = c.crm_medico

            JOIN prontuario pr
                ON pr.consulta_id = c.codigo

            WHERE c.crm_medico = ?

            ORDER BY c.data_hora DESC

        """;

        return jdbcTemplate.query(
                sql,
                rowMapperCompleto,
                crm
        );
    }

    public Consulta buscarPorCodigo(Integer codigo) {


        String sql = """

        SELECT 
            c.codigo,
            c.data_hora,
            c.data_hora_volta,
            c.observacao,

            p.cpf,
            p.nome AS paciente_nome,
            p.contato AS paciente_contato,

            m.crm,
            m.nome AS medico_nome,
            m.especialidade


        FROM consulta c


        JOIN paciente p
        ON p.cpf = c.cpf_paciente


        JOIN medico m
        ON m.crm = c.crm_medico


        WHERE c.codigo = ?

        """;


        return jdbcTemplate.queryForObject(
                sql,
                rowMapperCompleto,
                codigo
        );

    }





    public void salvar(Consulta consulta) {

        String sql = """

            INSERT INTO consulta
            (
                data_hora,
                data_hora_volta,
                observacao,
                cpf_paciente,
                crm_medico
            )

            VALUES (?, ?, ?, ?, ?)

            """;

        jdbcTemplate.update(
                sql,
                consulta.getDataHora(),
                consulta.getDataHoraVolta(),
                consulta.getObservacao(),
                consulta.getCpfPaciente(),
                consulta.getCrmMedico()
        );
    }





    public void atualizar(Consulta consulta) {


        String sql = """

        UPDATE consulta

        SET 
            data_hora = ?,
            data_hora_volta = ?,
            observacao = ?,
            cpf_paciente = ?,
            crm_medico = ?


        WHERE codigo = ?

        """;


        jdbcTemplate.update(
        	    sql,
        	    consulta.getDataHora(),
        	    consulta.getDataHoraVolta(),
        	    consulta.getObservacao(),
        	    consulta.getCpfPaciente(),
        	    consulta.getCrmMedico(),
        	    consulta.getCodigo()
        	);

    }





    public void excluir(Integer codigo) {


        String sql = """

        DELETE FROM consulta
        WHERE codigo = ?

        """;


        jdbcTemplate.update(sql, codigo);

    }



    public Consulta buscarPorId(Integer id) {

        return buscarPorCodigo(id);

    }
    
    public void salvarRetorno(Integer codigo,
            LocalDateTime dataHora){

    		String sql = """

    				UPDATE consulta

    					SET data_hora_volta = ?

    				WHERE codigo = ?

    				""";

    		jdbcTemplate.update(
    				sql,
    				dataHora,
    				codigo
    				);

    }
    
    public List<Consulta> listarRetornosPorMedico(String crm) {

        String sql = """

            SELECT
                c.codigo,
                c.data_hora,
                c.data_hora_volta,
                c.observacao,

                p.cpf,
                p.nome AS paciente_nome,
                p.contato AS paciente_contato,

                m.crm,
                m.nome AS medico_nome,
                m.especialidade

            FROM consulta c

            JOIN paciente p
                ON p.cpf = c.cpf_paciente

            JOIN medico m
                ON m.crm = c.crm_medico

            JOIN prontuario pr
                ON pr.consulta_id = c.codigo

            WHERE c.crm_medico = ?
              AND c.data_hora_volta IS NOT NULL

            ORDER BY c.data_hora_volta

        """;

        return jdbcTemplate.query(
                sql,
                rowMapperCompleto,
                crm
        );
    }

}