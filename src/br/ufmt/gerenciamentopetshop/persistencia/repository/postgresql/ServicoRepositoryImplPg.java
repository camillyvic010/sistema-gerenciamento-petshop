/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Servico;
import br.ufmt.gerenciamentopetshop.persistencia.repository.ServicoRepository;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

/**
 *
 * @author aconf
 */
public class ServicoRepositoryImplPg implements ServicoRepository {

    public BancoDados banco = new BancoDados();
    
    public void inserir(Servico servico) {
        
        String sql = "INSERT INTO servico (tipo, valor_base, preco_variavel) VALUES (";
        sql = sql + "'" + servico.getTipo() + "', ";
        sql = sql + servico.getValorBase() + ", ";
        sql = sql + servico.isPrecoVariavel()+ ");";
        System.out.println(sql);
        try {
            banco.executarSql(sql);
        } catch (Exception erro){
            erro.printStackTrace();
            throw new RuntimeException("Erro ao salvar!");
        }
    }

    public List<Servico> buscar() {
        List<Servico> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM servico;";
        System.out.println(sql);
        try {
            ResultSet rs = banco.executarConsulta(sql);
            while(rs.next()){
                Servico s = new Servico();
                s.setTipo(rs.getString("tipo"));
                s.setValorBase(rs.getFloat("valor_base"));
                s.setPrecoVariavel(rs.getBoolean("preco_variavel"));
                s.setId(rs.getInt("id"));
                
                lista.add(s);
                
            }
        } catch (Exception erro){
            erro.printStackTrace();
            throw new RuntimeException("Erro ao buscar!");
        } finally {
            banco.fecharConexao();
        }
        return lista;
    }

    public void alterar(Servico servico) {
        
        String sql = "UPDATE servico SET tipo = ?, valor_base = ?, preco_variavel = ? WHERE id = ?;";
        banco.executarSql(sql, servico.getTipo(), servico.getValorBase(), servico.isPrecoVariavel(), servico.getId());
    }

    public void deletar(Servico servico) {
        
        String sql = "DELETE FROM servico WHERE id = ?;";
        banco.executarSql(sql, servico.getId());
    }
    
    
}
