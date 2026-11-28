/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

/**
 *
 * @author aconf
 */
public class BancoDados {
    
    private Connection conexao;
    
    public void abrirConexao(){
        try {
            conexao = DriverManager.getConnection("jdbc:postgresql://localhost:5433/PetShop", "postgres", "123456");
        } catch (Exception erro){
            erro.printStackTrace();
            throw new RuntimeException("Falha na conexão!");
        }
    }
    
    public void fecharConexao(){
        try {
            conexao.close();
        } catch (Exception erro){
            erro.printStackTrace();
            throw new RuntimeException("Falha na conexão!");
        }
    }
    
    public void executarSql(String sql) {
        abrirConexao();
        try {
            conexao.createStatement().execute(sql);
        } catch (Exception erro) {
            erro.printStackTrace();
            throw new RuntimeException("Erro ao executar comando SQL!");
        } finally {
            fecharConexao();
        }
        
    }
    
    public void executarSql(String sql, Object... valores) {
        abrirConexao();
        try {
            PreparedStatement pstm = conexao.prepareStatement(sql);
        
            for (int i = 0; i < valores.length; i++) {
            pstm.setObject(i + 1, valores[i]);
            }
        
            pstm.execute();
        } catch (Exception erro) {
            erro.printStackTrace();
            throw new RuntimeException("Erro ao executar comando SQL!");
        } finally {
            fecharConexao();
        }
    }
    
    
    public ResultSet executarConsulta(String sql) {
        abrirConexao();
        try {
            return conexao.createStatement().executeQuery(sql);
        } catch (Exception erro) {
            erro.printStackTrace();
            throw new RuntimeException ("Erro ao executar comando SQL!");
        } 
    }

    public Connection getConexao() {
        return conexao;
    }

    public void setConexao(Connection conexao) {
        this.conexao = conexao;
    }
    
}
