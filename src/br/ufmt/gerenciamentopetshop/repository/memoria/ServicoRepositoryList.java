/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.repository.memoria;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Servico;
import br.ufmt.gerenciamentopetshop.persistencia.repository.ServicoRepository;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aconf
 */
public class ServicoRepositoryList implements ServicoRepository {
     private List<Servico> banco = new ArrayList<>();
    
    @Override
    public void inserir(Servico servico) {
        System.out.println("Inserindo serviço.");
        banco.add(servico);
    }

    @Override
    public List<Servico> buscar() {
        System.out.println("Retornando a lista.");
        return banco;
    }

    @Override
    public void alterar(Servico servico) {
           System.out.println("Alterando serviço.");
        for (int i = 0; i < banco.size(); i++) {
            if (servico.getId() == banco.get(i).getId()) {
                banco.set(i, servico);
            }
        }
    }

    @Override
    public void deletar(Servico servico) {
    System.out.println("Deletando serviço.");
        for (int i = 0; i < banco.size(); i++) {
            if (servico.getId() == banco.get(i).getId()) {
                banco.remove(i);
            }
        }
    }
    
    
}
