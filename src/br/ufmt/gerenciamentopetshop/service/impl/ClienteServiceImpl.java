/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.service.impl;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Cliente;
import br.ufmt.gerenciamentopetshop.persistencia.repository.ClienteRepository;
import br.ufmt.gerenciamentopetshop.persistencia.repository.RepositoryAbstractFactory;
import br.ufmt.gerenciamentopetshop.service.ClienteService;
import br.ufmt.gerenciamentopetshop.service.dto.ClienteDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aconf
 */
public class ClienteServiceImpl implements ClienteService {

    private ClienteRepository repository = RepositoryAbstractFactory.criarClienteRepository();
    
    private void validar(ClienteDTO dto) {
        if(dto.getNome() == null || dto.getNome().trim().isEmpty()) {
            throw new RuntimeException("O campo nome não pode estar vazio");
        }
        
        if(dto.getCpf() == null || dto.getCpf().trim().isEmpty()) {
            throw new RuntimeException("O campo CPF não pode estar vazio");
        }
        
        if(dto.getTelefone() == null || dto.getTelefone().trim().isEmpty()) {
            throw new RuntimeException("O campo telefone não pode estar vazio");
        }
    }
    
    private Cliente mapear(ClienteDTO dto){
        Cliente cliente = new Cliente();
        cliente.setCpf(dto.getCpf());
        cliente.setNome(dto.getNome());
        cliente.setTelefone(dto.getTelefone());
        
        try {
            int id = Integer.parseInt(dto.getId());
            cliente.setId(id);
        } catch (NumberFormatException erro){
            System.out.println("Novo cadastro (Sem ID)");
        }
        
        return cliente;
    }
    
    private ClienteDTO mapear(Cliente c) {
        ClienteDTO dto = new ClienteDTO();
        dto.setCpf(c.getCpf());
        dto.setNome(c.getNome());
        dto.setTelefone(c.getTelefone());
        dto.setId(c.getId() + "");
        
        return dto;
    }
    
    @Override
    public void salvar(ClienteDTO dto) {
        validar(dto);
        
        Cliente cliente = mapear(dto);
        if (cliente.getId() > 0) {
            repository.alterar(cliente);
        } else {
            repository.inserir(cliente);
        }
        
        System.out.println("Salvo!!!");
    }

    @Override
    public List<ClienteDTO> buscarTodos() {
        List<ClienteDTO> lista = new ArrayList<>();
        List<Cliente> banco = repository.buscar();
        
        for (Cliente cliente : banco) {
            lista.add(mapear(cliente));
        }
        
        return lista;
    }

    @Override
    public void deletar(String id) {
        Cliente cliente = new Cliente();
        cliente.setId(Integer.parseInt(id));
        repository.deletar(cliente);
    }
    
}
