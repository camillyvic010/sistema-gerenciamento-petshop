/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Funcionario;
import br.ufmt.gerenciamentopetshop.persistencia.repository.FuncionarioRepository;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

/**
 *
 * @author aconf
 */
public class FuncionarioRepositoryImplPg implements FuncionarioRepository {
    
    public BancoDados banco = new BancoDados();

    @Override
    public void inserir(Funcionario funcionario) {
        String sql = "INSERT INTO funcionario (nome, cargo, telefone) VALUES (";
        sql = sql + "'" + funcionario.getNome() + "', ";
        sql = sql + "'" + funcionario.getCargo() + "', ";
        sql = sql + "'" + funcionario.getTelefone()+ "');";
        System.out.println(sql);
        try {
            banco.executarSql(sql);
        } catch (Exception erro){
            erro.printStackTrace();
            throw new RuntimeException("Erro ao salvar!");
        }
    }

    @Override
    public List<Funcionario> buscar() {
         List<Funcionario> lista = new ArrayList<>();
        
        String sql = "SELECT * FROM funcionario;";
        System.out.println(sql);
        try {
            ResultSet rs = banco.executarConsulta(sql);
            while(rs.next()){
                Funcionario f = new Funcionario();
                f.setNome(rs.getString("nome"));
                f.setCargo(rs.getString("cargo"));
                f.setTelefone(rs.getString("telefone"));
                f.setId(rs.getInt("id"));
                
                lista.add(f);
                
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
    public void alterar(Funcionario funcionario) {
        String sql = "UPDATE funcionario SET nome = ?, cargo = ?, telefone = ? WHERE id = ?;";
        banco.executarSql(sql, funcionario.getNome(), funcionario.getCargo(), funcionario.getTelefone(), funcionario.getId());
    }

    @Override
    public void deletar(Funcionario funcionario) {
        String sql = "DELETE FROM funcionario WHERE id = ?;";
        banco.executarSql(sql, funcionario.getId());
    }
    
    
}
