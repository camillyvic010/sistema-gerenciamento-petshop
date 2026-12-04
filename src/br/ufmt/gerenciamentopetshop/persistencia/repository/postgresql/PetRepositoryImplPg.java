/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository.postgresql;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Cliente;
import br.ufmt.gerenciamentopetshop.persistencia.entidade.Pet;
import br.ufmt.gerenciamentopetshop.persistencia.repository.PetRepository;
import java.util.List;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author aconf
 */
public class PetRepositoryImplPg implements PetRepository {

    public BancoDados banco = new BancoDados();
    
    @Override
    public void inserir(Pet pet) {
        String sql = "INSERT INTO pet (nome, porte, especie, nascimento, cliente_id) VALUES (";
        sql = sql + "'" + pet.getNome() + "', ";
        sql = sql + "'" + pet.getPorte() + "', ";
        sql = sql + "'" + pet.getEspecie() + "', ";
        sql = sql + (pet.getNascimento() == null ? "NULL, " : "'" + pet.getNascimento() + "', ");
        sql = sql + pet.getDono().getId() + ");";
        System.out.println(sql);
        try {
            banco.executarSql(sql);
        } catch (Exception erro){
            erro.printStackTrace();
            throw new RuntimeException("Erro ao salvar!");
        }
    }

    @Override
    public List<Pet> buscar() {
        List<Pet> lista = new ArrayList<>();
        
        String sql = "SELECT pet.id, pet.nome, pet.porte, pet.especie, pet.nascimento, "
           + "cliente.id AS cliente_id, cliente.nome AS cliente_nome "
           + "FROM pet "
           + "INNER JOIN cliente ON pet.cliente_id = cliente.id;";
        System.out.println(sql);
        try {
            ResultSet rs = banco.executarConsulta(sql);
            while(rs.next()){
                Pet p = new Pet();
                p.setNome(rs.getString("nome"));
                p.setPorte(rs.getString("porte"));
                p.setEspecie(rs.getString("especie"));
                p.setId(rs.getInt("id"));
                java.sql.Date dataSql = rs.getDate("nascimento");
                if (dataSql != null) {
                    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
                    p.setNascimento(sdf.format(dataSql));
                } else {
                    p.setNascimento("");
                }
                
                Cliente dono = new Cliente();
                dono.setId(rs.getInt("cliente_id"));
                dono.setNome(rs.getString("cliente_nome"));
                p.setDono(dono);
                
                lista.add(p);
                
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
    public void alterar(Pet pet) {
        java.sql.Date dataSql = null;
        if (pet.getNascimento() != null && !pet.getNascimento().trim().isEmpty()) {
            java.time.LocalDate ld = java.time.LocalDate.parse(
                pet.getNascimento(),
                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")
            );
            dataSql = java.sql.Date.valueOf(ld);
        }
    
        String sql = "UPDATE pet SET nome = ?, porte = ?, especie = ?, nascimento = ?, cliente_id = ? WHERE id = ?;";
        banco.executarSql(sql, pet.getNome(), pet.getPorte(), pet.getEspecie(), dataSql, pet.getDono().getId(), pet.getId());
    }

    @Override
    public void deletar(Pet pet) {
        String sql = "DELETE FROM pet WHERE id = ?;";
        banco.executarSql(sql, pet.getId());
    }
    
    
}
