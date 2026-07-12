package br.edu.ifpe.clinica.repository;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import br.edu.ifpe.clinica.model.ItemReceituario;
import br.edu.ifpe.clinica.model.Medicamento;
import br.edu.ifpe.clinica.model.Receituario;

@Repository
public class ItemReceituarioRepository {

    private final JdbcTemplate jdbcTemplate;

    public ItemReceituarioRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // =====================================================
    // LISTAR ITENS DO RECEITUÁRIO
    // =====================================================

    public List<ItemReceituario> listarPorReceituario(Integer codigoReceituario) {

        String sql = """
            SELECT
                i.codigo,
                i.receituario_id,
                i.medicamento_id,
                i.dosagem,
                i.intervalo_entre_doses,
                i.observacao,

                m.nome,
                m.tipo_dosagem

            FROM item_receituario i

            JOIN medicamento m
                 ON i.medicamento_id = m.codigo

            WHERE i.receituario_id = ?

            ORDER BY m.nome
        """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> {

            ItemReceituario item = new ItemReceituario();

            item.setCodigo(
                    rs.getInt("codigo"));

            item.setDosagem(
                    rs.getInt("dosagem"));

            item.setIntervaloEntreDoses(
                    rs.getInt("intervalo_entre_doses"));

            item.setObservacao(
                    rs.getString("observacao"));

            Receituario receituario = new Receituario();

            receituario.setCodigo(
                    rs.getInt("receituario_id"));

            Medicamento medicamento = new Medicamento();

            medicamento.setCodigo(
                    rs.getInt("medicamento_id"));

            medicamento.setNome(
                    rs.getString("nome"));

            medicamento.setTipoDosagem(
                    rs.getString("tipo_dosagem"));

            item.setReceituario(receituario);
            item.setMedicamento(medicamento);

            return item;

        }, codigoReceituario);
    }

    // =====================================================
    // SALVAR ITEM
    // =====================================================

    public void salvar(ItemReceituario item) {

        String sql = """
            INSERT INTO item_receituario
            (
                receituario_id,
                medicamento_id,
                dosagem,
                intervalo_entre_doses,
                observacao
            )

            VALUES (?, ?, ?, ?, ?)
        """;

        jdbcTemplate.update(

                sql,

                item.getReceituario().getCodigo(),

                item.getMedicamento().getCodigo(),

                item.getDosagem(),

                item.getIntervaloEntreDoses(),

                item.getObservacao()

        );
    }

}