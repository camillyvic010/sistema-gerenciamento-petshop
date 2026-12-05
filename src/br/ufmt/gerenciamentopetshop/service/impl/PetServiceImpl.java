/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.service.impl;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Cliente;
import br.ufmt.gerenciamentopetshop.persistencia.entidade.Pet;
import br.ufmt.gerenciamentopetshop.persistencia.repository.PetRepository;
import br.ufmt.gerenciamentopetshop.persistencia.repository.RepositoryAbstractFactory;
import br.ufmt.gerenciamentopetshop.service.PetService;
import br.ufmt.gerenciamentopetshop.service.dto.PetDTO;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aconf
 */
public class PetServiceImpl implements PetService {

    private PetRepository repository = RepositoryAbstractFactory.criarPetRepository();
    
    private void validar(PetDTO dto) {
        if (dto.getNome() == null || dto.getNome().equals("")) {
            throw new RuntimeException("O campo nome não pode estar vazio");
        } 
        
        if(dto.getPorte() == null || dto.getPorte().equals("S")) {
            throw new RuntimeException("Selecione o porte do pet");
        }
        
        if(dto.getEspecie() == null || dto.getEspecie().equals("")) {
            throw new RuntimeException("O campo espécie não pode estar vazio");
        }
        
        if(dto.getDonoId() == null || dto.getDonoId().equals("")) {
            throw new RuntimeException("O campo Id do dono não pode estar vazio");
        }
        
        if(dto.getNascimento() != null && !dto.getNascimento().equals("  /  /    ") && !dto.getNascimento().trim().isEmpty()) {
            try {
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                        .withResolverStyle(ResolverStyle.STRICT);
                LocalDate.parse(dto.getNascimento(), fmt);
            } catch (DateTimeParseException e) {
                throw new RuntimeException("Data inválida!");
            }
        }
            
        try {
            int id = Integer.parseInt(dto.getDonoId().trim());
            if (id < 1) {
                throw new RuntimeException("O Id do dono deve ser maior que zero");
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException("O ID do dono deve ser um número inteiro válido");
        }
        
    }
    
    private Pet mapear(PetDTO dto){
        Pet pet = new Pet();
        pet.setPorte(dto.getPorte());
        pet.setNome(dto.getNome());
        pet.setEspecie(dto.getEspecie());
        if (dto.getNascimento() != null && dto.getNascimento().equals("  /  /    ")) {
            pet.setNascimento(null);
        } else {
            pet.setNascimento(dto.getNascimento());
        }
        
        try {
            int id = Integer.parseInt(dto.getId());
            pet.setId(id);
        } catch (NumberFormatException erro){
            System.out.println("Novo cadastro (Sem ID)");
        }
        
        Cliente dono = new Cliente();
        dono.setId(Integer.parseInt(dto.getDonoId().trim()));
        pet.setDono(dono);
        
        return pet;
    }
    
    private PetDTO mapear(Pet p) {
        PetDTO dto = new PetDTO();
        dto.setPorte(p.getPorte());
        dto.setNome(p.getNome());
        dto.setEspecie(p.getEspecie());
        dto.setNascimento(p.getNascimento());
        dto.setId(p.getId() + "");
        
        
        dto.setDonoId(String.valueOf(p.getDono().getId()));
        dto.setDonoNome(p.getDono().getNome());
        
        return dto;
    }
    
    @Override
    public void salvar(PetDTO dto) {
        validar(dto);
        
        Pet pet = mapear(dto);
        if (pet.getId() > 0) {
            repository.alterar(pet);
        } else {
            repository.inserir(pet);
        }
        
        System.out.println("Salvo!!!");
    }

    @Override
    public List<PetDTO> buscarTodos() {
        List<PetDTO> lista = new ArrayList<>();
        List<Pet> banco = repository.buscar();
        
        for (Pet pet : banco) {
            lista.add(mapear(pet));
        }
        
        return lista;
    }

    @Override
    public void deletar(String id) {
        Pet pet = new Pet();
        pet.setId(Integer.parseInt(id));
        repository.deletar(pet);
    }
    
}
