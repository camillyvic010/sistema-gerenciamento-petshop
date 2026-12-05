/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.ufmt.gerenciamentopetshop.service;

import br.ufmt.gerenciamentopetshop.service.impl.AgendamentoServiceImpl;
import br.ufmt.gerenciamentopetshop.service.impl.ClienteServiceImpl;
import br.ufmt.gerenciamentopetshop.service.impl.FuncionarioServiceImpl;
import br.ufmt.gerenciamentopetshop.service.impl.PetServiceImpl;
import br.ufmt.gerenciamentopetshop.service.impl.ServicoServiceImpl;

/**
 *
 * @author aconf
 */
public class ServiceAbstractFactory {
    
    public static ClienteService criarClienteService() {
        return new ClienteServiceImpl();
    }
    
    public static FuncionarioService criarFuncionarioService() {
        return new FuncionarioServiceImpl();
    }
    
    public static PetService criarPetService() {
        return new PetServiceImpl();
    }
    
    public static ServicoService criarServicoService() {
        return new ServicoServiceImpl();
    }
    
    public static AgendamentoService criarAgendamentoService() {
        return new AgendamentoServiceImpl();
    }
}
