/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Agendamento;
import br.ufmt.gerenciamentopetshop.persistencia.entidade.Funcionario;
import br.ufmt.gerenciamentopetshop.persistencia.entidade.Pet;
import br.ufmt.gerenciamentopetshop.persistencia.repository.AgendamentoRepository;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.time.LocalTime;

/**
 *
 * @author aconf
 */
public class AgendamentoRepositoryImplPg implements AgendamentoRepository {
    
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public BancoDados banco = new BancoDados();
    
    @Override
    public void inserir(Agendamento agendamento) {
        
        LocalDate dataAgendamento = null;
        if (agendamento.getData() != null && !agendamento.getData().trim().isEmpty()) {
            dataAgendamento = LocalDate.parse(agendamento.getData(), fmt);
        }
        
        String sql = "INSERT INTO agendamento (data, hora, pet_id, funcionario_id) VALUES (";
        sql = sql + "'" + dataAgendamento + "', ";
        sql = sql + "'" + agendamento.getHora() + "', ";
        sql = sql + agendamento.getPet().getId() + ", ";
        sql = sql + agendamento.getFuncionario().getId() + ");";
        System.out.println(sql);
        try {
            banco.executarSql(sql);
        } catch (Exception erro){
            erro.printStackTrace();
            throw new RuntimeException("Erro ao salvar!");
        }
    }

    @Override
    public List<Agendamento> buscar() {
        List<Agendamento> lista = new ArrayList<>();
        
        String sql = "SELECT agendamento.id, agendamento.data, agendamento.hora, "
           + "pet.id AS pet_id, pet.nome AS pet_nome, "
           + "funcionario.id AS funcionario_id, funcionario.nome AS funcionario_nome "
           + "FROM agendamento "
           + "INNER JOIN pet ON agendamento.pet_id = pet.id "
           + "INNER JOIN funcionario ON agendamento.funcionario_id = funcionario.id;";
        System.out.println(sql);
        try {
            ResultSet rs = banco.executarConsulta(sql);
            while(rs.next()){
                Agendamento a = new Agendamento();
                a.setId(rs.getInt("id"));
                a.setData(rs.getDate("data").toLocalDate().format(fmt));
                a.setHora(rs.getString("hora").substring(0, 5));
                
                Pet pet = new Pet();
                pet.setId(rs.getInt("pet_id"));
                pet.setNome(rs.getString("pet_nome"));
                a.setPet(pet);
                
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("funcionario_id"));
                f.setNome(rs.getString("funcionario_nome"));
                a.setFuncionario(f);
                
                lista.add(a);
                
            }
        } catch (Exception erro){
            erro.printStackTrace();
            throw new RuntimeException("Erro ao buscar!");
        } finally {
            banco.fecharConexao();
        }
        return lista;
    }

    @Override
    public void alterar(Agendamento agendamento) {
        LocalDate dataAgendamento = LocalDate.parse(agendamento.getData(), fmt);
        LocalTime horaAgendamento = LocalTime.parse(agendamento.getHora());
    
        String sql = "UPDATE agendamento SET data = ?, hora = ?, pet_id = ?, funcionario_id = ? WHERE id = ?;";
        banco.executarSql(sql, dataAgendamento, horaAgendamento, agendamento.getPet().getId(), agendamento.getFuncionario().getId(), agendamento.getId());
    }

    @Override
    public void deletar(Agendamento agendamento) {
        String sql = "DELETE FROM agendamento WHERE id = ?;";
        banco.executarSql(sql, agendamento.getId());
    }
    
    
}
