/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.service;

import br.ufmt.gerenciamentopetshop.service.dto.FuncionarioDTO;
import java.util.List;

/**
 *
 * @author aconf
 */
public interface FuncionarioService {
    
    public void salvar(FuncionarioDTO dto);
    public List<FuncionarioDTO> buscarTodos();
    public void deletar(String id);
    
}
