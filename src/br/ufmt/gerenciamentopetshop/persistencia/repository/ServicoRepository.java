/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Servico;
import java.util.List;

/**
 *
 * @author aconf
 */
public interface ServicoRepository {
    
    public void inserir(Servico servico);
    public List<Servico> buscar();
    public void alterar(Servico servico);
    public void deletar(Servico servico);
    
}
