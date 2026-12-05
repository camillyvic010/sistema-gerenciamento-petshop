/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.repository.memoria;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Agendamento;
import br.ufmt.gerenciamentopetshop.persistencia.repository.AgendamentoRepository;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aconf
 */
public class AgendamentoRepositoryList implements AgendamentoRepository {

    private List<Agendamento> banco = new ArrayList<>();
    
    @Override
    public void inserir(Agendamento agendamento) {
        System.out.println("Inserindo agendamento.");
        banco.add(agendamento);
    }

    @Override
    public List<Agendamento> buscar() {
        System.out.println("Retornando a lista.");
        return banco;
    }

    @Override
    public void alterar(Agendamento agendamento) {
           System.out.println("Alterando agendamento.");
        for (int i = 0; i < banco.size(); i++) {
            if (agendamento.getId() == banco.get(i).getId()) {
                banco.set(i, agendamento);
            }
        }
    }

    @Override
    public void deletar(Agendamento agendamento) {
    System.out.println("Deletando agendamento.");
        for (int i = 0; i < banco.size(); i++) {
            if (agendamento.getId() == banco.get(i).getId()) {
                banco.remove(i);
            }
        }
    }
    
}
