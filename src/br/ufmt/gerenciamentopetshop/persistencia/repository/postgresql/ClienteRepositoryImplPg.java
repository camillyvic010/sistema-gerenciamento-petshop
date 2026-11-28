/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Cliente;
import br.ufmt.gerenciamentopetshop.persistencia.repository.ClienteRepository;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author aconf
 */
public class ClienteRepositoryImplPg implements ClienteRepository {

    public BancoDados banco = new BancoDados();
    
    @Override
    public void inserir(Cliente cliente) {
        
        String sql = "INSERT INTO cliente (nome, cpf, telefone) VALUES (";
        sql = sql + "'" + cliente.getNome() + "', ";
        sql = sql + "'" + cliente.getCpf() + "', ";
        sql = sql + "'" + cliente.getTelefone()+ "');";
        System.out.println(sql);
        try {
            banco.executarSql(sql);
        } catch (Exception erro){
            erro.printStackTrace();
            throw new RuntimeException("Erro ao salvar!");
        }
    }

    @Override
    public List<Cliente> buscar() {
        List<Cliente> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM cliente;";
        System.out.println(sql);
        try {
            ResultSet rs = banco.executarConsulta(sql);
            while(rs.next()){
                Cliente c = new Cliente();
                c.setNome(rs.getString("nome"));
                c.setCpf(rs.getString("cpf"));
                c.setTelefone(rs.getString("telefone"));
                c.setId(rs.getInt("id"));
                
                lista.add(c);
                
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
    public void alterar(Cliente cliente) {
        
        String sql = "UPDATE cliente SET nome = ?, cpf = ?, telefone = ? WHERE id = ?;";
        banco.executarSql(sql, cliente.getNome(), cliente.getCpf(), cliente.getTelefone(), cliente.getId());
    }

    @Override
    public void deletar(Cliente cliente) {
        
        String sql = "DELETE FROM cliente WHERE id = ?;";
        banco.executarSql(sql, cliente.getId());
    }
    
}
