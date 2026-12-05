/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.service;

import br.ufmt.gerenciamentopetshop.service.dto.AgendamentoDTO;
import java.util.List;

/**
 *
 * @author aconf
 */
public interface AgendamentoService {
    public void salvar(AgendamentoDTO dto);
    public List<AgendamentoDTO> buscarTodos();
    public void deletar(String id);
}
