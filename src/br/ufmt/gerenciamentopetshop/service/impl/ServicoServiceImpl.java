/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.service.impl;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Servico;
import br.ufmt.gerenciamentopetshop.persistencia.repository.RepositoryAbstractFactory;
import br.ufmt.gerenciamentopetshop.persistencia.repository.ServicoRepository;
import br.ufmt.gerenciamentopetshop.service.ServicoService;
import br.ufmt.gerenciamentopetshop.service.dto.ServicoDTO;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author aconf
 */
public class ServicoServiceImpl implements ServicoService {
    
    private ServicoRepository repository = RepositoryAbstractFactory.criarServicoRepository();
    
    private void validar(ServicoDTO dto) {
        if(dto.getTipo() == null || dto.getTipo().trim().isEmpty()) {
            throw new RuntimeException("O campo tipo não pode estar vazio");
        }
        
        if(dto.getValorBase() == null || dto.getValorBase().trim().isEmpty()) {
            throw new RuntimeException("O campo valor não pode estar vazio");
        } 
        
        try {
            String texto = dto.getValorBase().trim()
                .replace("R$", "")
                .replace(".", "")
                .replace(",", ".");
            float valor = Float.parseFloat(texto);
            if (valor <= 0) {
                throw new RuntimeException("O valor base deve ser maior que zero!");
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException("Valor base inválido!");
        }
        
        if (dto.getPrecoVariavel() == null || dto.getPrecoVariavel().equals("Selecione...")) {
            throw new RuntimeException("Selecione se o preço é variável!");
        }
    }
    
    private Servico mapear(ServicoDTO dto){
        Servico servico = new Servico();
        servico.setTipo(dto.getTipo());
        servico.setPrecoVariavel("Sim".equalsIgnoreCase(dto.getPrecoVariavel()));
        
        String texto = dto.getValorBase().trim()
            .replace("R$", "")
            .replace(".", "")
            .replace(",", ".");
        servico.setValorBase(Float.parseFloat(texto));
        
        try {
            int id = Integer.parseInt(dto.getId());
            servico.setId(id);
        } catch (NumberFormatException erro){
            System.out.println("Novo cadastro (Sem ID)");
        }
        
        return servico;
    }
    
    private ServicoDTO mapear(Servico s) {
        ServicoDTO dto = new ServicoDTO();
        dto.setTipo(s.getTipo());
        dto.setValorBase(String.format("%.2f", s.getValorBase()));
        dto.setPrecoVariavel(s.isPrecoVariavel() ? "Sim" : "Não");
        dto.setId(s.getId() + "");
        
        return dto;
    }
    
    @Override
    public void salvar(ServicoDTO dto) {
        validar(dto);
        
        Servico servico = mapear(dto);
        if (servico.getId() > 0) {
            repository.alterar(servico);
        } else {
            repository.inserir(servico);
        }
        
        System.out.println("Salvo!!!");
    }

    @Override
    public List<ServicoDTO> buscarTodos() {
        List<ServicoDTO> lista = new ArrayList<>();
        List<Servico> banco = repository.buscar();
        
        for (Servico servico : banco) {
            lista.add(mapear(servico));
        }
        
        return lista;
    }

    @Override
    public void deletar(String id) {
        Servico servico = new Servico();
        servico.setId(Integer.parseInt(id));
        repository.deletar(servico);
    }
    
    
}
