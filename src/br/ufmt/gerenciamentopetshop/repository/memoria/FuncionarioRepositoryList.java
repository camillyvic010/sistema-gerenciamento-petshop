/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.repository.memoria;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Funcionario;
import br.ufmt.gerenciamentopetshop.persistencia.repository.FuncionarioRepository;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aconf
 */
public class FuncionarioRepositoryList implements FuncionarioRepository {

     private List<Funcionario> banco = new ArrayList<>();
    
    @Override
    public void inserir(Funcionario funcionario) {
        System.out.println("Inserindo funcionário.");
        banco.add(funcionario);
    }

    @Override
    public List<Funcionario> buscar() {
        System.out.println("Retornando a lista.");
        return banco;
    }

    @Override
    public void alterar(Funcionario funcionario) {
           System.out.println("Alterando funcionário.");
        for (int i = 0; i < banco.size(); i++) {
            if (funcionario.getId() == banco.get(i).getId()) {
                banco.set(i, funcionario);
            }
        }
    }

    @Override
    public void deletar(Funcionario funcionario) {
    System.out.println("Deletando funcionário.");
        for (int i = 0; i < banco.size(); i++) {
            if (funcionario.getId() == banco.get(i).getId()) {
                banco.remove(i);
            }
        }
    }
    
}
