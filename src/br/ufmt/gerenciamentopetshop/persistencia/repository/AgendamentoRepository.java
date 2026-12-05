/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Agendamento;
import java.util.List;

/**
 *
 * @author aconf
 */
public interface AgendamentoRepository {
    
    public void inserir(Agendamento agendamento);
    public List<Agendamento> buscar();
    public void alterar(Agendamento agendamento);
    public void deletar(Agendamento agendamento);
    
}
