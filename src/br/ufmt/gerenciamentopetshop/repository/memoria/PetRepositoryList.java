/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.repository.memoria;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Pet;
import br.ufmt.gerenciamentopetshop.persistencia.repository.PetRepository;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aconf
 */
public class PetRepositoryList implements PetRepository {

    private List<Pet> banco = new ArrayList<>();
    
    @Override
    public void inserir(Pet pet) {
        System.out.println("Inserindo pet.");
        banco.add(pet);
    }

    @Override
    public List<Pet> buscar() {
        System.out.println("Retornando a lista.");
        return banco;
    }

    @Override
    public void alterar(Pet pet) {
           System.out.println("Alterando pet.");
        for (int i = 0; i < banco.size(); i++) {
            if (pet.getId() == banco.get(i).getId()) {
                banco.set(i, pet);
            }
        }
    }

    @Override
    public void deletar(Pet pet) {
    System.out.println("Deletando pet.");
        for (int i = 0; i < banco.size(); i++) {
            if (pet.getId() == banco.get(i).getId()) {
                banco.remove(i);
            }
        }
    }
    
}
