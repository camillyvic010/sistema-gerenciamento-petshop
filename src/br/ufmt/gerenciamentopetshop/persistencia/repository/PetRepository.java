/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.persistencia.repository;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Pet;
import java.util.List;

/**
 *
 * @author aconf
 */
public interface PetRepository {
    
    public void inserir(Pet pet);
    public List<Pet> buscar();
    public void alterar(Pet pet);
    public void deletar(Pet pet);
    
}
