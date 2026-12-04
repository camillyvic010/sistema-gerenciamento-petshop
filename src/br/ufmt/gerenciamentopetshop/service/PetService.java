/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.service;

import br.ufmt.gerenciamentopetshop.service.dto.PetDTO;
import java.util.List;

/**
 *
 * @author aconf
 */
public interface PetService {
    public void salvar(PetDTO dto);
    public List<PetDTO> buscarTodos();
    public void deletar(String id);
}
