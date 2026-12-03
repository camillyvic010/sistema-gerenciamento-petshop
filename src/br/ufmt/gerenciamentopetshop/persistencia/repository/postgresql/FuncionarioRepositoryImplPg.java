/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Funcionario;
import br.ufmt.gerenciamentopetshop.persistencia.repository.FuncionarioRepository;
import java.util.List;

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
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void alterar(Funcionario funcionario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void deletar(Funcionario funcionario) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
