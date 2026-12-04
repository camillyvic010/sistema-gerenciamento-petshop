/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.service.impl;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Funcionario;
import br.ufmt.gerenciamentopetshop.persistencia.repository.FuncionarioRepository;
import br.ufmt.gerenciamentopetshop.persistencia.repository.RepositoryAbstractFactory;
import br.ufmt.gerenciamentopetshop.service.FuncionarioService;
import br.ufmt.gerenciamentopetshop.service.dto.FuncionarioDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aconf
 */
public class FuncionarioServiceImpl implements FuncionarioService {
    
    private FuncionarioRepository repository = RepositoryAbstractFactory.criarFuncionarioRepository();
    
    private void validar(FuncionarioDTO dto) {
        if (dto.getNome() == null || dto.getNome().trim().isEmpty()) {
            throw new RuntimeException("O campo nome não pode estar vazio");
        } 
        
        
        if(dto.getTelefone() == null || dto.getTelefone().trim().isEmpty()) {
            throw new RuntimeException("O campo telefone não pode estar vazio");
        }
        
        if(dto.getCargo() == null || dto.getCargo().trim().isEmpty()) {
            throw new RuntimeException("O campo cargo não pode estar vazio");
        }
    }
    
    private Funcionario mapear(FuncionarioDTO dto){
        Funcionario funcionario = new Funcionario();
        funcionario.setCargo(dto.getCargo());
        funcionario.setNome(dto.getNome());
        funcionario.setTelefone(dto.getTelefone());
        
        try {
            int id = Integer.parseInt(dto.getId());
            funcionario.setId(id);
        } catch (NumberFormatException erro){
            System.out.println("Novo cadastro (Sem ID)");
        }
        
        return funcionario;
    }
    
    private FuncionarioDTO mapear(Funcionario f) {
        FuncionarioDTO dto = new FuncionarioDTO();
        dto.setCargo(f.getCargo());
        dto.setNome(f.getNome());
        dto.setTelefone(f.getTelefone());
        dto.setId(f.getId() + "");
        
        return dto;
    }

    @Override
    public void salvar(FuncionarioDTO dto) {
        validar(dto);
        
        Funcionario funcionario = mapear(dto);
        if (funcionario.getId() > 0) {
            repository.alterar(funcionario);
        } else {
            repository.inserir(funcionario);
        }
        
        System.out.println("Salvo!!!");
    }

    @Override
    public List<FuncionarioDTO> buscarTodos() {
        List<FuncionarioDTO> lista = new ArrayList<>();
        List<Funcionario> banco = repository.buscar();
        
        for (Funcionario funcionario : banco) {
            lista.add(mapear(funcionario));
        }
        
        return lista;
    }

    @Override
    public void deletar(String id) {
        Funcionario funcionario = new Funcionario();
        funcionario.setId(Integer.parseInt(id));
        repository.deletar(funcionario);
    }
    
}
