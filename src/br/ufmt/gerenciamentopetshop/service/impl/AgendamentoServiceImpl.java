/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.service.impl;

import br.ufmt.gerenciamentopetshop.persistencia.entidade.Agendamento;
import br.ufmt.gerenciamentopetshop.persistencia.entidade.Funcionario;
import br.ufmt.gerenciamentopetshop.persistencia.entidade.Pet;
import br.ufmt.gerenciamentopetshop.persistencia.repository.AgendamentoRepository;
import br.ufmt.gerenciamentopetshop.persistencia.repository.RepositoryAbstractFactory;
import br.ufmt.gerenciamentopetshop.service.AgendamentoService;
import br.ufmt.gerenciamentopetshop.service.dto.AgendamentoDTO;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 *
 * @author aconf
 */
public class AgendamentoServiceImpl implements AgendamentoService {

    private AgendamentoRepository repository = RepositoryAbstractFactory.criarAgendamentoRepository();
    
    private void validar(AgendamentoDTO dto) {
        
        if (dto.getData() == null || dto.getData().equals("  /  /    ")) {
            throw new RuntimeException("O campo data não pode estar vazio");
        } 
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                    .withResolverStyle(ResolverStyle.STRICT);
            LocalDate.parse(dto.getData(), fmt);
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Data inválida!");
        }
        
        if(dto.getHora() == null || dto.getHora().equals("  :  ")) {
            throw new RuntimeException("O campo hora não pode estar vazio");
        }
        try {
            LocalTime.parse(dto.getHora());
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Hora inválida!");
        }
        
        if(dto.getIdPet() == null || dto.getIdPet().equals("")) {
            throw new RuntimeException("O campo Id do pet não pode estar vazio");
        }
        
        if(dto.getIdFuncionario() == null || dto.getIdFuncionario().equals("")) {
            throw new RuntimeException("O campo Id do funcionário não pode estar vazio");
        }
                
        try {
            int id = Integer.parseInt(dto.getIdPet().trim());
            if (id < 1) {
                throw new RuntimeException("O Id do pet deve ser maior que zero");
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException("O ID do pet deve ser um número inteiro válido");
        }
        
        try {
            int id = Integer.parseInt(dto.getIdFuncionario().trim());
            if (id < 1) {
                throw new RuntimeException("O Id do funcionario deve ser maior que zero");
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException("O ID do funcionario deve ser um número inteiro válido");
        }
        
    }
    
    private Agendamento mapear(AgendamentoDTO dto){
        Agendamento agendamento = new Agendamento();
        agendamento.setData(dto.getData());
        agendamento.setHora(dto.getHora());
        
        try {
            int id = Integer.parseInt(dto.getId());
            agendamento.setId(id);
        } catch (NumberFormatException erro){
            System.out.println("Novo cadastro (Sem ID)");
        }
        
        Pet pet = new Pet();
        pet.setId(Integer.parseInt(dto.getIdPet().trim()));
        agendamento.setPet(pet);
        
        Funcionario funcionario = new Funcionario();
        funcionario.setId(Integer.parseInt(dto.getIdFuncionario().trim()));
        agendamento.setFuncionario(funcionario);
        
        return agendamento;
    }
    
    private AgendamentoDTO mapear(Agendamento a) {
        AgendamentoDTO dto = new AgendamentoDTO();
        dto.setData(a.getData());
        dto.setHora(a.getHora());
        dto.setId(a.getId() + "");
        
        dto.setIdPet(String.valueOf(a.getPet().getId()));
        dto.setNomePet(a.getPet().getNome());
        
        dto.setIdFuncionario(String.valueOf(a.getFuncionario().getId()));
        dto.setNomeFuncionario(a.getFuncionario().getNome());
        
        
        return dto;
    }
    
    @Override
    public void salvar(AgendamentoDTO dto) {
        validar(dto);
        
        Agendamento agendamento = mapear(dto);
        if (agendamento.getId() > 0) {
            repository.alterar(agendamento);
        } else {
            repository.inserir(agendamento);
        }
        
        System.out.println("Salvo!!!");
    }

    @Override
    public List<AgendamentoDTO> buscarTodos() {
        List<AgendamentoDTO> lista = new ArrayList<>();
        List<Agendamento> banco = repository.buscar();
        
        for (Agendamento agendamento : banco) {
            lista.add(mapear(agendamento));
        }
        
        return lista;
    }

    @Override
    public void deletar(String id) {
        Agendamento agendamento = new Agendamento();
        agendamento.setId(Integer.parseInt(id));
        repository.deletar(agendamento);
    }
    
}
